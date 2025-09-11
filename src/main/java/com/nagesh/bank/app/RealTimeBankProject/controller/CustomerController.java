package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.dto.CreateCustomerRequest;
import com.nagesh.bank.app.RealTimeBankProject.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService svc;
public CustomerController(CustomerService svc) {
    this.svc = svc;
}
    @PostMapping("/saveCustomer")
    public ResponseEntity<?> create(@Valid @RequestBody CreateCustomerRequest r) {
        var c = svc.register(r);
        return ResponseEntity.ok(c);
    }
    @GetMapping("/{customerId}")
    public Map<String, Object> getCredit(@PathVariable String customerId) {
        return Map.of("creditScore", 750, "eligibleLoan", true);
    }
}