package com.lyraintelligence.sentinel.domain.entity;

import com.lyraintelligence.sentinel.domain.enums.TransactionStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "transactions")
public class Transaction extends BaseEntity{

    @Column(name = "transaction_ref", nullable = false, unique = true, length = 50)
    private String transactionRef;

    @Column(name = "idempotency_key", nullable = false, unique = true ,length = 50)
    private String idempotencyKey;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "source_account_id", nullable = false)
    private Account sourceAccount;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "target_account_id", nullable = false)
    private Account targetAccount;

    @Column(name = "amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TransactionStatus status = TransactionStatus.PENDING;

    @Column(name = "risk_score", nullable = false)
    private Integer riskScore = 0;

    @Column(name = "failure_reason", length = 255)
    private String failureReason;

    public Transaction() {
    }

    public Transaction(String transactionRef, String idempotencyKey, Account sourceAccount, Account targetAccount, BigDecimal amount, TransactionStatus status, Integer riskScore) {
        this.transactionRef = transactionRef;
        this.idempotencyKey = idempotencyKey;
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
        this.amount = amount;
        this.status = status;
        this.riskScore = riskScore;
    }

    public void approve(int riskScore){
        this.status = TransactionStatus.APPROVED;
        this.riskScore = riskScore;
    }

    public void block(int riskScore,String reason){
        this.status = TransactionStatus.BLOCKED;
        this.riskScore = riskScore;
        this.failureReason = reason;
    }

    public void fail(String reason){
        this.status = TransactionStatus.FAILED;
        this.failureReason = reason;
    }

    //Getters

    public BigDecimal getAmount() {
        return amount;
    }

    public String getTransactionRef() {
        return transactionRef;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public Account getSourceAccount() {
        return sourceAccount;
    }

    public Account getTargetAccount() {
        return targetAccount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public Integer getRiskScore() {
        return riskScore;
    }

    public String getFailureReason() {
        return failureReason;
    }
}
