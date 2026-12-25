package com.lyraintelligence.sentinel.domain.rules;

import com.lyraintelligence.sentinel.domain.entity.Account;

import java.math.BigDecimal;

public class LargeAmountRule implements RiskRule{

    private static final BigDecimal HIGH_AMOUNT_THRESHOLD = new BigDecimal("50000.0000");

    @Override
    public int evaluate(Account sourceAccount, Account targetAccount, BigDecimal amount) {
        if(amount.compareTo(HIGH_AMOUNT_THRESHOLD) > 0){
            return 40;
        }
        return 0;
    }

    @Override
    public String getRuleName() {
        return "LARGE_AMOUNT_THRESHOLD";
    }

    @Override
    public String getReason() {
        return "Transaction exceeds standard monitoring threshold";
    }
}
