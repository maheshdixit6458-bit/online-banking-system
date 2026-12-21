package com.maxbank.onlinebankingsystem.dto;

import com.maxbank.onlinebankingsystem.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(Long id,
                                  TransactionType transactionType,
                                  BigDecimal amount,
                                  String description,
                                  String sourceAccountNumber,
                                  String destinationAccountNumber,
                                  LocalDateTime createdAt
                                  ) {

}
