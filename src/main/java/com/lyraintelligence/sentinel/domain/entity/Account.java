package com.lyraintelligence.sentinel.domain.entity;

import com.lyraintelligence.sentinel.domain.enums.AccountStatus;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account extends BaseEntity{

    @Column(name = "account_number", nullable = false, unique = true,length = 30)
    private String accountNumber;

    @Column(name = "owner_name",nullable = false,length = 100)
    private String ownerName;

    @Column(name = "balance",nullable = false, precision = 19,scale = 4)
    private BigDecimal balance = BigDecimal.ZERO;

    @Column(name="daily_limit", nullable = false,precision = 19,scale = 4)
    private BigDecimal dailyLimit;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private AccountStatus status = AccountStatus.ACTIVE;

    public Account() {
    }

    public Account(String accountNumber, BigDecimal balance, String ownerName, BigDecimal dailyLimit, AccountStatus status) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.ownerName = ownerName;
        this.dailyLimit = dailyLimit;
        this.status = status;
    }

    public void debit(BigDecimal amount){
        if(this.status != AccountStatus.ACTIVE){
            throw new IllegalStateException("Account status is not active: " + this.accountNumber);
        }

        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalStateException("Debit amount must be positive");
        }

        if(this.balance.compareTo(amount) < 0){
            throw new IllegalStateException("Insufficient balance");
        }

        this.balance = this.balance.subtract(amount);
    }

    public void credit(BigDecimal amount){
        if(this.status != AccountStatus.ACTIVE){
            throw new IllegalStateException("Account status is not active: " + this.accountNumber);
        }

        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalStateException("Credit amount must be positive");
        }

        this.balance = this.balance.add(amount);
    }

    public void freeze(){
        this.status = AccountStatus.FROZEN;
    }

    //Getters

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public BigDecimal getDailyLimit() {
        return dailyLimit;
    }

    public AccountStatus getStatus() {
        return status;
    }
}
