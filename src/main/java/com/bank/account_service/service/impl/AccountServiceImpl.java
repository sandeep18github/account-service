package com.bank.account_service.service.impl;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.entity.Account;
import com.bank.account_service.exception.ResourceNotFoundException;
import com.bank.account_service.repository.AccountRepository;
import com.bank.account_service.service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository){
        this.accountRepository = accountRepository;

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
}
