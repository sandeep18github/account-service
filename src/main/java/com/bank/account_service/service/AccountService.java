package com.bank.account_service.service;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;

public interface AccountService {

    String createAccount(CreateAccountRequest request);

    AccountResponse getAccount(String accountNumber);
}
