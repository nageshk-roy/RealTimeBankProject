package com.nagesh.bank.app.RealTimeBankProject.controller;

import com.nagesh.bank.app.RealTimeBankProject.service.EmiScheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/emi")
public class EmiController {
    private final EmiScheduler emiScheduler;

    public EmiController(EmiScheduler emiScheduler) {
            this.emiScheduler = emiScheduler;
    }

    @PostMapping("/run-now")
    public String runEmiNow() {
        emiScheduler.runNow();
        return "EMI process triggered manually";
    }
}
