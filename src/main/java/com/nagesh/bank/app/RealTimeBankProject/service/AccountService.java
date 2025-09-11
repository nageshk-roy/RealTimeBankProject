package com.nagesh.bank.app.RealTimeBankProject.service;


import com.nagesh.bank.app.RealTimeBankProject.entity.*;
import com.nagesh.bank.app.RealTimeBankProject.dto.TransferRequest;
import com.nagesh.bank.app.RealTimeBankProject.repo.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepo accountRepo;
    private final TransactionRepo txnRepo;
    private final AuditService  auditService;
   // private final NotificationService notificationService; // stubbed

    public Account createAccount(Long customerId, String currency) {
        String accNo = "ACC" + UUID.randomUUID().toString().replace("-", "").substring(0,12);
        Account account=new Account();
        account.setAccountNumber(accNo);
        account.setCustomerId(customerId);
        account.setBalance(BigDecimal.ZERO);
        account.setStatus(Account.Status.ACTIVE);
        return accountRepo.save(account);
    }

    public Account getByNumber(String acc) {
        return accountRepo.findByAccountNumber(acc)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    @Transactional
    public Account deposit(String accNo, BigDecimal amount, String externalId) {
        if (amount.signum() <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be > 0");
        // Idempotency check
        Optional<TransactionRecord> existing = txnRepo.findByExternalId(externalId);
        if (existing.isPresent())
            return accountRepo.findByAccountNumber(existing.get().getToAccount()).orElseThrow();

        var account = accountRepo.findByAccountNumberForUpdate(accNo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        account.setBalance(account.getBalance().add(amount));
        // create transaction record
        TransactionRecord transactionRecord=new TransactionRecord();
        transactionRecord.setAmount(amount);
        transactionRecord.setExternalId(externalId);
        transactionRecord.setToAccount(accNo);
        transactionRecord.setStatus(TransactionRecord.Status.COMPLETED);
        transactionRecord.setFromAccount("SYSTEM");
        txnRepo.save(transactionRecord);
        // notification (async stub)
       // notificationService.notifyTx(tr);
        return account;
    }

    @Transactional
    public Account withdraw(String accNo, BigDecimal amount, String externalId) {
        if (amount.signum() <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be > 0");
        Optional<TransactionRecord> existing = txnRepo.findByExternalId(externalId);
        if (existing.isPresent())
            return accountRepo.findByAccountNumber(existing.get().getFromAccount()).orElseThrow();
        var acc = accountRepo.findByAccountNumberForUpdate(accNo).orElseThrow();
        if (acc.getBalance().compareTo(amount) < 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient funds");
        acc.setBalance(acc.getBalance().subtract(amount));
        TransactionRecord transactionRecord=new TransactionRecord();
        transactionRecord.setAmount(amount);
        transactionRecord.setExternalId(externalId);
        transactionRecord.setToAccount(accNo);
        transactionRecord.setStatus(TransactionRecord.Status.COMPLETED);
        transactionRecord.setFromAccount("SYSTEM");
        txnRepo.save(transactionRecord);
      //  notificationService.notifyTx(tr);
        return acc;
    }

    @Transactional
    public void transfer(String idempotencyKey, TransferRequest req) {

        try {


            if (idempotencyKey == null || idempotencyKey.isBlank())
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Idempotency-Key required");

            // If already processed, return silently (idempotent)
            if (txnRepo.findByExternalId(idempotencyKey).isPresent()) return;

            // deterministic lock order to prevent deadlocks
            String a1 = req.getFromAccount(),
                    a2 = req.getToAccount();
            String first = a1.compareTo(a2) <= 0 ? a1 : a2;
            String second = first.equals(a1) ? a2 : a1;

            var acc1 = accountRepo.findByAccountNumberForUpdate(first).orElseThrow();
            var acc2 = accountRepo.findByAccountNumberForUpdate(second).orElseThrow();

            // map from locked entities back to logical from/to
            Account from = acc1.getAccountNumber().equals(a1) ? acc1 : acc2;
            Account to = from == acc1 ? acc2 : acc1;

       /* if (!from.getCurrency.equals(req.getCurrency()) || !to.getCurrency().equals(req.getCurrency()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Currency mismatch");*/

            if (from.getBalance().compareTo(req.getAmount()) < 0)
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient funds");

            // perform transfer
            from.setBalance(from.getBalance().subtract(req.getAmount()));
            to.setBalance(to.getBalance().add(req.getAmount()));

            TransactionRecord transactionRecord = new TransactionRecord();
            transactionRecord.setAmount(req.getAmount());
            transactionRecord.setToAccount(req.getToAccount());
            transactionRecord.setStatus(TransactionRecord.Status.COMPLETED);
            transactionRecord.setFromAccount(req.getFromAccount());
            // Success Audit (will commit if transaction commits)
            auditService.saveAuditEvent("TRANSFER", "SUCCESS", "From " + req.getFromAccount() + " to " + req.getToAccount());
            txnRepo.save(transactionRecord);

        } catch (Exception e) {
            // Failure Audit (always committed, even if main txn rolls back)
            auditService.saveAuditEvent("TRANSFER", "FAILED", e.getMessage());
            throw e; // rollback the main transfer
        }  // publish/notify (sync stub)
        //notificationService.notifyTx(tr);
    }
}

