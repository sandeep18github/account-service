package com.bank.account_service.service.impl;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.TransferResponse;
import com.bank.account_service.entity.Account;
import com.bank.account_service.entity.Transaction;
import com.bank.account_service.exception.BadRequestException;
import com.bank.account_service.exception.ResourceNotFoundException;
import com.bank.account_service.repository.AccountRepository;
import com.bank.account_service.repository.TransactionRespository;
import com.bank.account_service.service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    private final TransactionRespository transactionRespository;

    public AccountServiceImpl(AccountRepository accountRepository, TransactionRespository transactionRespository){
        this.accountRepository = accountRepository;
        this.transactionRespository = transactionRespository;
    }


    @Override
    @Transactional
    public String createAccount(CreateAccountRequest request) {

        Account account = new Account();

        account.setAccountNumber(UUID.randomUUID().toString());
        account.setCustomerId(request.getCustomerId());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getInitialBalance());
        account.setCurrency(request.getCurrency());
        account.setStatus("ACTIVE");
//        account.setCreatedAt(LocalDateTime.now());
//        account.setCreatedBy("SYSTEM");

        accountRepository.save(account);

        return account.getAccountNumber();
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getAccount(String accountNumber) {

        Account account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with: "+ accountNumber));
        return AccountResponse.builder()
                            .accountNumber(account.getAccountNumber())
                            .customerId(account.getCustomerId())
                            .accountType(account.getAccountType())
                            .balance(account.getBalance())
                            .currency(account.getCurrency())
                            .status(account.getStatus())
                            .build();
    }

    @Override
    @Transactional
    public TransferResponse moneyTransfer(TransferRequest request) {
        // Fetch both accounts with optimistic locking
        Account from =accountRepository.findById(request.getFromAccount())
                .orElseThrow(()-> new ResourceNotFoundException("From Account not found: "+request.getFromAccount()));

        Account to =accountRepository.findById(request.getToAccount())
                .orElseThrow(()-> new ResourceNotFoundException("To Account not found: "+request.getToAccount()));

        // Check sufficient balance
        if(from.getBalance().compareTo(request.getAmount()) < 0){
            throw new BadRequestException("Insufficient Balance");
        }

        // Debit & Credit
        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));

        accountRepository.save(from);
        accountRepository.save(to);

        // Save transaction
        Transaction txn = new Transaction();
        txn.setFromAccount(from.getAccountNumber());
        txn.setToAccount(to.getAccountNumber());
        txn.setAmount(request.getAmount());
        txn.setCurrency(from.getCurrency());
        transactionRespository.save(txn);



        return TransferResponse.builder().fromAccount(request.getFromAccount())
                .toAccount(request.getToAccount())
                .status("SUCCESS")
                .message("Transfer Completed")
                .build();

    }
}
