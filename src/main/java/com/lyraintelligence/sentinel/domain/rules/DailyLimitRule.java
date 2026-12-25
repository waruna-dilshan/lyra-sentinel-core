package com.lyraintelligence.sentinel.domain.rules;

import com.lyraintelligence.sentinel.domain.entity.Account;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DailyLimitRule implements RiskRule{
    @Override
    public int evaluate(Account sourceAccount, Account targetAccount, BigDecimal amount) {
        if(amount.compareTo(sourceAccount.getDailyLimit()) > 0){
            return 75;
        }
        return 0;
    }

    @Override
    public String getRuleName() {
        return "DAILY_LIMIT_CHECK";
    }

    @Override
    public String getReason() {
        return "Transaction amount exceeds account daily limit";
    }
}
