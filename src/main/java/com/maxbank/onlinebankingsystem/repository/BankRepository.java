package com.maxbank.onlinebankingsystem.repository;

import com.maxbank.onlinebankingsystem.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankRepository
        extends JpaRepository<BankAccount,Long> {
    //check if an account number already exists
    boolean existsByAccountNumber(String accountNumber);

    //Find a Bank account by Account number

    Optional<BankAccount> findByAccountNumber(String accountNumber);
    //Why Optional? Because the account may or may not exist.
    // If it exists, it will return the account,
    // otherwise it will return an empty Optional.
    //Find an all accounts by Customer ID
    List<BankAccount> findByCustomerId(Long customerId);
}
