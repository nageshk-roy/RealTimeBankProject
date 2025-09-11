package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.dto.TransferRequest;
import com.nagesh.bank.app.RealTimeBankProject.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final AccountService svc;

    public TransferController(AccountService svc) {
        this.svc = svc;
    }

    @PostMapping("/trasfer")
    public ResponseEntity<?> transfer(@RequestHeader("Idempotency-Key") String idempotencyKey, @Valid @RequestBody TransferRequest req) {
        svc.transfer(idempotencyKey, req);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{customerId}")
    public Map<String, Object> getTransactions(@PathVariable String customerId) {
        return Map.of("transactions", List.of("TXN1001 - Debit 2000", "TXN1002 - Credit 500"));
    }
}