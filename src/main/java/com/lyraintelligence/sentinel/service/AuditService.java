package com.lyraintelligence.sentinel.service;

import com.lyraintelligence.sentinel.domain.entity.AuditLog;
import com.lyraintelligence.sentinel.domain.enums.RiskLevel;
import com.lyraintelligence.sentinel.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void logEvent(
            String eventType,
            String accountNumber,
            String transactionRef,
            String triggeredRule,
            String description,
            RiskLevel riskLevel,
            String ipAddress) {

        AuditLog log = new AuditLog(
                eventType,
                accountNumber,
                transactionRef,
                triggeredRule,
                description,
                riskLevel,
                ipAddress
        );
        auditLogRepository.save(log);
    }

    // පහසුවෙන් call කරන්න පුළුවන් overloaded method එකක් (ipAddress/triggeredRule නැති වෙලාවට)
    public void logEvent(String transactionRef, String accountNumber, String eventType, String description, RiskLevel riskLevel) {
        logEvent(eventType, accountNumber, transactionRef, null, description, riskLevel, "SYSTEM");
    }
}