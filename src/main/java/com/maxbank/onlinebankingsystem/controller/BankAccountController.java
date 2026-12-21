package com.maxbank.onlinebankingsystem.controller;

import com.maxbank.onlinebankingsystem.dto.BankAccountRequest;
import com.maxbank.onlinebankingsystem.dto.BankAccountResponse;
import com.maxbank.onlinebankingsystem.service.BankAccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    public BankAccountController (BankAccountService bankAccountService){
        this.bankAccountService = bankAccountService;
    }

    //Create a new Bank account
    @PostMapping("/customer/{customerId}")
    public ResponseEntity<BankAccountResponse> createAccount(
            @PathVariable Long customerId,
            @Valid @RequestBody BankAccountRequest request){

        BankAccountResponse response = bankAccountService.createAccount(customerId,request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
    //Get account using account number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<BankAccountResponse> getAccount(
            @PathVariable String accountNumber)
    {
        return ResponseEntity.ok(
                bankAccountService.getAccount(accountNumber));
    }
    //Get all accounts for a customer using customer ID
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<BankAccountResponse>> getCustomerAccounts(
            @PathVariable Long customerId){
        return  ResponseEntity.ok(
                bankAccountService.getCustomerAccounts(customerId)
        );
    }

}
