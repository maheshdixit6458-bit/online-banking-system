package com.maxbank.onlinebankingsystem.dto;

import com.maxbank.onlinebankingsystem.enums.AccountType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BankAccountResponse(
        Long id,
        String accountNumber,
        AccountType accountType,
        BigDecimal balance,
        String customerName,
        LocalDateTime createdAt
) {
}
