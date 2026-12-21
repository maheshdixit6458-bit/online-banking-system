package com.maxbank.onlinebankingsystem.service;

import com.maxbank.onlinebankingsystem.dto.TransactionRequest;
import com.maxbank.onlinebankingsystem.dto.TransactionResponse;
import com.maxbank.onlinebankingsystem.entity.BankAccount;
import com.maxbank.onlinebankingsystem.entity.Transaction;
import com.maxbank.onlinebankingsystem.enums.TransactionType;
import com.maxbank.onlinebankingsystem.repository.BankRepository;
import com.maxbank.onlinebankingsystem.repository.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final BankRepository bankRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            BankRepository bankRepository){
        this.transactionRepository = transactionRepository;
        this.bankRepository = bankRepository;

    }
    //Main Method Decides which transaction to perform based on the request
    @Transactional
    public TransactionResponse createTransaction(
            String accountNumber,
            TransactionRequest request
    ){if (request.amount() == null ||
            request.amount().compareTo(BigDecimal.ZERO)<=0){
        throw  new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Amount must be Grater than zero"
        );
    }if (request.transactionType() == null){
    throw new ResponseStatusException(
            HttpStatus.BAD_REQUEST,
        "Transaction Type is required");
    }
        BankAccount sourceAccount = findAccount(accountNumber);
        return switch (request.transactionType()){
            case DEPOSIT -> deposit(sourceAccount,request);
            case WITHDRAWAL -> withdrawal(sourceAccount,request);
            case TRANSFER -> transfer(sourceAccount,request);
        };
    }
    public List<TransactionResponse> getTransactionHistory(String accountNumber){
        //1. Find the account by account number
        BankAccount account = findAccount(accountNumber);
        //2.Find transaction where this ac is source and destination
        List<Transaction> transactions =
                transactionRepository
                        .findBySourceAccountIdOrDestinationAccountIdOrderByCreatedAtDesc(
                                account.getId(),
                                account.getId()
                        );
        //3.Convert Transaction entities into TransactionResponse DTOs
        return transactions.stream()
                .map(this::mapToResponse)
                .toList();
    }
    //Find the account by account number
    private BankAccount findAccount(String accountNumber){
        return bankRepository.findByAccountNumber(accountNumber).
                orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
        "Bank account not found"));
    }
    //Deposit money into the account
    private TransactionResponse deposit(
            BankAccount account,
            TransactionRequest request){
        account.setBalance(
                account.getBalance().add(request.amount()));
        bankRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setDestinationAccount(account);

        Transaction savedTransaction =
                transactionRepository.save(transaction);

        return mapToResponse(savedTransaction);
    }
    //Withdraw money from the account
    private TransactionResponse withdrawal(
            BankAccount account,
            TransactionRequest request){
        if (account.getBalance().compareTo(request.amount()) < 0){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
            "Insufficient funds for withdrawal");
        }
        account.setBalance(account.getBalance().subtract(request.amount()));
        bankRepository.save(account);
        Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.WITHDRAWAL);
        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setSourceAccount(account);

        Transaction savedTransaction =
                transactionRepository.save(transaction);

        return mapToResponse(savedTransaction);
    }
    //Transfer money from one account to another

    private TransactionResponse transfer(
            BankAccount sourceAccount,
            TransactionRequest request) {

        String destinationNumber = request.destinationAccountNumber();

        // 1. Validate destination account number
        if (destinationNumber == null || destinationNumber.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Destination account number is required"
            );
        }

        // 2. Find destination account
        BankAccount destinationAccount = findAccount(destinationNumber);

        // 3. Prevent transferring to the same account
        if (sourceAccount.getId().equals(destinationAccount.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot transfer money to the same account"
            );
        }

        // 4. Check sufficient balance
        if (sourceAccount.getBalance().compareTo(request.amount()) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient balance for transfer"
            );
        }

        // 5. Update balances
        sourceAccount.setBalance(
                sourceAccount.getBalance().subtract(request.amount())
        );

        destinationAccount.setBalance(
                destinationAccount.getBalance().add(request.amount())
        );

        bankRepository.save(sourceAccount);
        bankRepository.save(destinationAccount);

        // 6. Create transaction record
        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setSourceAccount(sourceAccount);
        transaction.setDestinationAccount(destinationAccount);

        // 7. Save transaction
        Transaction savedTransaction = transactionRepository.save(transaction);

        return mapToResponse(savedTransaction);
    }


    // Convert Transaction entity into TransactionResponse DTO
    private TransactionResponse mapToResponse(Transaction transaction) {

        String sourceAccountNumber =
                transaction.getSourceAccount() == null
                        ? null
                        : transaction.getSourceAccount().getAccountNumber();

        String destinationAccountNumber =
                transaction.getDestinationAccount() == null
                        ? null
                        : transaction.getDestinationAccount().getAccountNumber();

        return new TransactionResponse(
                transaction.getId(),
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getDescription(),
                sourceAccountNumber,
                destinationAccountNumber,
                transaction.getCreatedAt()
        );
    }





}
