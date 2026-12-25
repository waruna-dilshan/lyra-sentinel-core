package com.lyraintelligence.sentinel.domain.rules;

import com.lyraintelligence.sentinel.domain.entity.Account;

import java.math.BigDecimal;

public interface RiskRule {

    int evaluate(Account sourceAccount, Account targetAccount, BigDecimal amount);

    String getRuleName();

    String getReason();

}
