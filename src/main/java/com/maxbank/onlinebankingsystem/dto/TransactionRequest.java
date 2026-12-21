package com.maxbank.onlinebankingsystem.dto;

import com.maxbank.onlinebankingsystem.enums.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransactionRequest(
        @NotNull(message = "Transaction Type is required")
        TransactionType transactionType,
        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01",message = "Amount must be Greater Than Zero")
        BigDecimal amount,

        String description,

        String destinationAccountNumber
) {


}
