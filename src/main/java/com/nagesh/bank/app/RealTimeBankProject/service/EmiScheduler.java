package com.nagesh.bank.app.RealTimeBankProject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EmiScheduler {
    @Autowired
     public  LoanService loanService;

    /**
     * Scheduled task to process due EMIs daily at 1 AM
     * Cron format: sec min hour day month day-of-week
     */
    // Runs every 1 minute
 //   @Scheduled(fixedRate = 60000) // 60,000 ms = 1 minute
//    @Scheduled(cron = "0 0 1 * * *") // every day at 01:00 AM
  //  @Scheduled(cron = "0 * * * * *") // sec min hour day month day-of-week
   // @Scheduled(initialDelay = 60000, fixedDelay = Long.MAX_VALUE)
    public void processEmis() {
        System.out.println("Running EMI scheduler at " + java.time.LocalDateTime.now());
        loanService.processDueEmis();
    }

    /**
     * Optional: run manually for testing
     */
    public void runNow() {
        System.out.println("Manual EMI run at " + java.time.LocalDateTime.now());
        loanService.processDueEmis();
    }
}
