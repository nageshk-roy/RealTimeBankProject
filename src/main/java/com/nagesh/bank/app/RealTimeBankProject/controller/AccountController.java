package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.dto.CreateAccountRequest;
import com.nagesh.bank.app.RealTimeBankProject.entity.Account;
import com.nagesh.bank.app.RealTimeBankProject.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService svc;

    public AccountController(AccountService svc) {
        this.svc = svc;
    }

    @PostMapping("/createAccount")
    public ResponseEntity<Account> create(@Valid @RequestBody CreateAccountRequest r) {
        var a = svc.createAccount(r.getCustomerId(), r.getCurrency());
        return ResponseEntity.ok(a);
    }

    @GetMapping("/{acc}") public ResponseEntity<Account> get(@PathVariable String acc) {
        return ResponseEntity.ok(svc.getByNumber(acc));
    }

    @PostMapping("/{acc}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable String acc, @RequestHeader(value="Idempotency-Key", required=false) String idempotencyKey, @RequestBody(required=true) java.util.Map<String,Object> body) {
        // simple request (amount)
        java.math.BigDecimal amount = new java.math.BigDecimal(String.valueOf(body.get("amount")));
        if (idempotencyKey==null) idempotencyKey = "deposit-" + java.util.UUID.randomUUID();
        return ResponseEntity.ok(svc.deposit(acc, amount, idempotencyKey));
    }

    @PostMapping("/{acc}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String acc, @RequestHeader(value="Idempotency-Key", required=false) String idempotencyKey, @RequestBody java.util.Map<String,Object> body) {
        java.math.BigDecimal amount = new java.math.BigDecimal(String.valueOf(body.get("amount")));
        if (idempotencyKey==null) idempotencyKey = "withdraw-" + java.util.UUID.randomUUID();
        return ResponseEntity.ok(svc.withdraw(acc, amount, idempotencyKey));
    }
    @GetMapping("/{customerId}")
    public Map<String, Object> getAccounts(@PathVariable String customerId) {
        return Map.of("balance", 25000, "loan", 5000);
    }
}
