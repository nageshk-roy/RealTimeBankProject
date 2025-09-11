package com.nagesh.bank.app.RealTimeBankProject.service;

import com.nagesh.bank.app.RealTimeBankProject.entity.AuditEvent;
import com.nagesh.bank.app.RealTimeBankProject.repo.AuditEventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuditService {

    public AuditEventRepository auditEventRepository;
    public AuditService(AuditEventRepository auditEventRepository) {
        this.auditEventRepository = auditEventRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveAuditEvent(String action, String status, String details) {
        AuditEvent auditEvent = new AuditEvent();
        auditEvent.setAction(action);
        auditEvent.setStatus(status);
        auditEvent.setDetails(details);
        auditEventRepository.save(auditEvent);
    }

}



