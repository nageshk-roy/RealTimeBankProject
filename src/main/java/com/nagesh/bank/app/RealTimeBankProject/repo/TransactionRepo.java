package com.nagesh.bank.app.RealTimeBankProject.repo;

import com.nagesh.bank.app.RealTimeBankProject.entity.TransactionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepo extends JpaRepository<TransactionRecord,Long> {
    Optional<TransactionRecord> findByExternalId(String externalId);
}
