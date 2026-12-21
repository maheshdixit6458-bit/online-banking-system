package com.maxbank.onlinebankingsystem.controller;

import com.maxbank.onlinebankingsystem.dto.TransactionRequest;
import com.maxbank.onlinebankingsystem.dto.TransactionResponse;
import com.maxbank.onlinebankingsystem.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    //Constructor injection
    public TransactionController(
            TransactionService transactionService
    ){
        this.transactionService = transactionService;
    }
    //Create a transaction
    @PostMapping("/{accountNumber}")
    public ResponseEntity<TransactionResponse> createTransaction(
            @PathVariable String accountNumber,
            @Valid @RequestBody TransactionRequest request
            ){
        TransactionResponse response =
                transactionService.createTransaction(
                        accountNumber,
                        request);
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> getTransactionHistory(
            @PathVariable String accountNumber
    ){
        List<TransactionResponse> transactions =
                transactionService.getTransactionHistory(
                        accountNumber
                );
        return ResponseEntity.ok(transactions);
    }
}
