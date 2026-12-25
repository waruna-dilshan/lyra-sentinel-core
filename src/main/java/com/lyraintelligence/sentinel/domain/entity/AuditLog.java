package com.lyraintelligence.sentinel.domain.entity;

import com.lyraintelligence.sentinel.domain.enums.RiskLevel;
import jakarta.persistence.*;

@Entity
@Table(name = "audit_log")
public class AuditLog extends BaseEntity{

    @Column(name = "event_type", nullable = false, updatable = false, length = 50)
    private String eventType;

    @Column(name = "account_number",updatable = false, length = 30)
    private String accountNumber;

    @Column(name = "transaction_ref",updatable = false, length = 50)
    private String transactionRef;

    @Column(name = "triggered_rule",updatable = false, length = 100)
    private String triggeredRule;

    @Column(name = "description", updatable = false, nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level",nullable = false,updatable = false,length = 20)
    private RiskLevel riskLevel;

    @Column(name = "ip_address",updatable = false,length = 45)
    private String ipAddress;

    public AuditLog() {
    }

    public AuditLog(String eventType, String accountNumber, String transactionRef, String triggeredRule, String description, RiskLevel riskLevel, String ipAddress) {
        this.eventType = eventType;
        this.accountNumber = accountNumber;
        this.transactionRef = transactionRef;
        this.triggeredRule = triggeredRule;
        this.description = description;
        this.riskLevel = riskLevel;
        this.ipAddress = ipAddress;
    }



    //Getters

    public String getEventType() {
        return eventType;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public String getTriggeredRule() {
        return triggeredRule;
    }

    public String getDescription() {
        return description;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public String getIpAddress() {
        return ipAddress;
    }
}
