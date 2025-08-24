package com.nagesh.bank.app.RealTimeBankProject.service;

import com.nagesh.bank.app.RealTimeBankProject.entity.TransactionRecord;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationService {
    // In production: send via Twilio / AWS SES / Kafka message to notification worker
    public void notifyTx(TransactionRecord tx) {
        // Simulate async: in real app use @Async or publish to Kafka
        log.info("NOTIFICATION: tx={} from={} to={} amount={}", tx.getExternalId(), tx.getFromAccount(), tx.getToAccount(), tx.getAmount());
    }
}
