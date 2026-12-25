package com.lyraintelligence.sentinel.service;

import com.lyraintelligence.sentinel.domain.entity.AuditLog;
import com.lyraintelligence.sentinel.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logEvent(String transactionRef, String accountNumber, String action, String details) {
        AuditLog log = new AuditLog(transactionRef, accountNumber, action, details);
        auditLogRepository.save(log);
    }
}