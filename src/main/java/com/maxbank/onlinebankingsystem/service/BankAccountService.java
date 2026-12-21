package com.maxbank.onlinebankingsystem.service;

import com.maxbank.onlinebankingsystem.dto.BankAccountRequest;
import com.maxbank.onlinebankingsystem.dto.BankAccountResponse;
import com.maxbank.onlinebankingsystem.entity.BankAccount;
import com.maxbank.onlinebankingsystem.entity.Customer;
import com.maxbank.onlinebankingsystem.repository.BankRepository;
import com.maxbank.onlinebankingsystem.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

@Service
public class BankAccountService {

    private final BankRepository bankRepository;
    private final CustomerRepository customerRepository;
 //SecureRandom is a class that provides an unpredicated strong random number generator.
 // It is used to generate random account numbers for bank accounts.
    private final SecureRandom secureRandom = new SecureRandom();

    public BankAccountService(
            BankRepository bankRepository,
            CustomerRepository customerRepository
    ){
        this.bankRepository = bankRepository;
        this.customerRepository = customerRepository;
    }
    @Transactional
    public BankAccountResponse createAccount(
            Long customerId,
            BankAccountRequest request
    ){
        Customer customer =  customerRepository.findById(customerId)
        .orElseThrow(()->new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Customer not Found"
        ));
        BankAccount account = new BankAccount();
        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(request.accountType());
        account.setBalance(BigDecimal.ZERO);
          account.setCustomer(customer);

          BankAccount savedAccount = bankRepository.save(account);

          return mapToResponse(savedAccount);
    }
    private String generateAccountNumber(){
        for (int attempt = 0;attempt < 10;attempt++){

            long number = 100_000_000_000L +
                     secureRandom.nextLong(100_000_000_000L);

            String accountNumber = String.valueOf(number);

            if (!bankRepository.existsByAccountNumber(accountNumber)){
                return accountNumber;
            }
        }
        throw new IllegalStateException(
                "unable to generate unique account number after 10 attempts"
        );
    }
    @Transactional(readOnly = true)
    public BankAccountResponse getAccount(String accountNumber){
        BankAccount account = bankRepository.findByAccountNumber(accountNumber)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Bank Account Not Found"
                ));
        return  mapToResponse(account);
    }
    @Transactional(readOnly = true)
    public List<BankAccountResponse> getCustomerAccounts(Long customerId){
        if (!customerRepository.existsById(customerId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer Not Found");
        }
        return bankRepository.findByCustomerId(customerId)
                .stream()
                .map(this::mapToResponse).toList();
    }
    private BankAccountResponse mapToResponse(BankAccount account){
        return new BankAccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getCustomer().getFullName(),
                account.getCreatedAt()
        );
    }



}
