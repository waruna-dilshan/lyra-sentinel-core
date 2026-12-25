package com.lyraintelligence.sentinel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank(message = "Account number is required")
        String accountNumber,

        @NotBlank(message = "Owner name is required")
        String ownerName,

        @NotNull(message = "Initial balance is required")
        @PositiveOrZero(message = "Initial balance cannot be negative")
        BigDecimal initialBalance,

        @NotNull(message = "Daily limit is required")
        @Positive(message = "Daily limit must be greater than zero")
        BigDecimal dailyLimit
) {}