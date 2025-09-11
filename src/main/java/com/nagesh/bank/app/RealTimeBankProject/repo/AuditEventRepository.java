package com.nagesh.bank.app.RealTimeBankProject.repo;

import com.nagesh.bank.app.RealTimeBankProject.entity.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditEventRepository  extends JpaRepository<AuditEvent,Long> {
}
