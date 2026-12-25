package com.lyraintelligence.sentinel.exception;

public class TransactionBlockedException extends RuntimeException {
    private final int riskScore;

    public TransactionBlockedException(String message,int riskScore) {
        super(message);
        this.riskScore = riskScore;
    }

    public int getRiskScore() {
        return riskScore;
    }
}
