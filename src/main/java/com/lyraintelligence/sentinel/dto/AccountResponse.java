package com.lyraintelligence.sentinel.dto;

import com.lyraintelligence.sentinel.domain.enums.AccountStatus;
import java.math.BigDecimal;

public record AccountResponse(
        String accountNumber,
        String ownerName,
        BigDecimal balance,
        BigDecimal dailyLimit,
        AccountStatus status
) {}