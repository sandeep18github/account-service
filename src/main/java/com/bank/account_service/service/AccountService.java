package com.bank.account_service.service;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.TransferResponse;

public interface AccountService {

    String createAccount(CreateAccountRequest request);

    AccountResponse getAccount(String accountNumber);

    TransferResponse moneyTransfer(TransferRequest request);
}
