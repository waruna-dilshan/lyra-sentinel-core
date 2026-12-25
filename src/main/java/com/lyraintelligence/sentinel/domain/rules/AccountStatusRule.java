package com.lyraintelligence.sentinel.domain.rules;

import com.lyraintelligence.sentinel.domain.entity.Account;
import com.lyraintelligence.sentinel.domain.enums.AccountStatus;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class AccountStatusRule implements RiskRule{
    @Override
    public int evaluate(Account sourceAccount, Account targetAccount, BigDecimal amount) {
        if(sourceAccount.getStatus() != AccountStatus.ACTIVE ||
        targetAccount.getStatus() != AccountStatus.ACTIVE){
            return 100;
        }
        return 0;
    }

    @Override
    public String getRuleName() {
        return "ACCOUNT_STATUS_CHECK";
    }

    @Override
    public String getReason() {
        return "Source or target account is not ACTIVE";
    }
}
