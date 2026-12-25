package com.lyraintelligence.sentinel.dto;

import com.lyraintelligence.sentinel.domain.enums.TransactionStatus;
import java.math.BigDecimal;

public record TransferResponse(
        String transactionRef,
        String sourceAccountNumber,
        String targetAccountNumber,
        BigDecimal amount,
        TransactionStatus status,
        int riskScore
) {}
