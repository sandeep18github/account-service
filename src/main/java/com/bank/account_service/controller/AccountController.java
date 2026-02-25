package com.bank.account_service.controller;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.TransferResponse;
import com.bank.account_service.entity.Account;
import com.bank.account_service.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<String> createAccount(@Valid @RequestBody CreateAccountRequest request){

        String accountNumber = accountService.createAccount(request);

        return ResponseEntity.ok(accountNumber);

    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String accountNumber){

        AccountResponse response = accountService.getAccount(accountNumber);

        return ResponseEntity.ok(response);

    }

    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> moneyTransfer(@Valid @RequestBody TransferRequest request){
        TransferResponse response = accountService.moneyTransfer(request);
        return ResponseEntity.ok(response);
    }
}
