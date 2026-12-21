package com.maxbank.onlinebankingsystem.dto;

import com.maxbank.onlinebankingsystem.enums.AccountType;
import jakarta.validation.constraints.NotNull;

public record BankAccountRequest(
        @NotNull(message = "Account Type is required")
       //@NotBlank are designed for String fields, not for enum types.
       // For enum types, you can use @NotNull instead.
        AccountType accountType
) {
}
