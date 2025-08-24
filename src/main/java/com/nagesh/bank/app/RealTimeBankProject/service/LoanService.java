package com.nagesh.bank.app.RealTimeBankProject.service;

import com.nagesh.bank.app.RealTimeBankProject.entity.Loan;
import com.nagesh.bank.app.RealTimeBankProject.repo.LoanRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    private final LoanRepo loanRepo;

    public LoanService(LoanRepo loanRepo) {
        this.loanRepo = loanRepo;
    }
        @Autowired
       public  AccountService accountService;

    /**
     * Process all due EMIs for active loans.
     * Called by EmiScheduler daily or manually.
     */
    @Transactional
    public void processDueEmis() {
        // Fetch all loans in APPROVED or DISBURSED status
        List<Loan> activeLoans = loanRepo.findAll().stream()
                .filter(loan -> "APPROVED".equals(loan.getStatus()) || "DISBURSED".equals(loan.getStatus()))
                .toList();

        for (Loan loan : activeLoans) {
            try {
                // Determine account number (for demo, assume ACC + customerId)
                String accountNumber = "ACC" + loan.getCustomerId();

                // Calculate EMI amount
                BigDecimal emiAmount = loan.getEmi();

                // Generate unique idempotency key for today
                String idempotencyKey = "emi-" + loan.getId() + "-" + LocalDate.now();

                // Withdraw EMI from customer account
                accountService.withdraw(accountNumber, emiAmount, idempotencyKey);

                System.out.println("EMI of " + emiAmount + " debited for loanId=" + loan.getId());

                // Update loan status to CLOSED if last EMI
                int paidMonths = loan.getDisbursedAt() != null
                        ? LocalDate.now().getMonthValue() - loan.getDisbursedAt().getMonthValue() + 1
                        : 0;

                if (paidMonths >= loan.getTenureMonths()) {
                    loan.setStatus("CLOSED");
                    loanRepo.save(loan);
                    System.out.println("LoanId=" + loan.getId() + " is now CLOSED");
                } else if ("APPROVED".equals(loan.getStatus())) {
                    loan.setStatus("DISBURSED");
                    loanRepo.save(loan);
                }

            } catch (Exception e) {
                // Handle failed EMI (e.g., insufficient balance)
                System.out.println("EMI failed for loanId=" + loan.getId() + ": " + e.getMessage());
                // Optionally: push notification to customer
            }
        }
    }
}
