package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.dto.TransferRequest;
import com.nagesh.bank.app.RealTimeBankProject.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final AccountService svc;

    public TransferController(AccountService svc) {
        this.svc = svc;
    }

    @PostMapping
    public ResponseEntity<?> transfer(@RequestHeader("Idempotency-Key") String idempotencyKey, @Valid @RequestBody TransferRequest req) {
        svc.transfer(idempotencyKey, req);
        return ResponseEntity.ok().build();
    }
}