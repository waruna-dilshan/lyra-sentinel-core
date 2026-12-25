package com.lyraintelligence.sentinel.dto;

import java.math.BigDecimal;

public record TransferRequest(
        String sourceAccountNumber,
        String targetAccountNumber,
        BigDecimal amount,
        String idempotencyKey
) {}