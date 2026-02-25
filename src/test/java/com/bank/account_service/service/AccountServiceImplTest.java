package com.bank.account_service.service;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.entity.Account;
import com.bank.account_service.exception.BadRequestException;
import com.bank.account_service.exception.ResourceNotFoundException;
import com.bank.account_service.repository.AccountRepository;
import com.bank.account_service.service.impl.AccountServiceImpl;
import javafx.beans.binding.When;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountServiceImpl accountService;

    @Test
    void getAccount_shouldReturnAccountResponse(){

        Account account = new Account();
        account.setAccountNumber("12345");
        account.setCustomerId("CUST3001");
        account.setBalance(BigDecimal.valueOf(3000));
        account.setAccountType("SAVINGS");
        account.setCurrency("INR");
        account.setStatus("ACTIVE");

        when(accountRepository.findById("12345")).thenReturn(Optional.of(account));

        AccountResponse response = accountService.getAccount("12345");

        assertEquals("12345",response.getAccountNumber());
        assertEquals("CUST3001",response.getCustomerId());


    }

    @Test
    void getAccount_shouldThrowException_whenNotFound(){
        when(accountRepository.findById("12345")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,()-> accountService.getAccount("12345"));
    }

    @Test
    void transferMoney_shouldThrowException_whenInsufficientBalnace(){

        Account from = new Account();
        from.setAccountNumber("ACC01");
        from.setBalance(BigDecimal.valueOf(300));

        Account to = new Account();
        to.setAccountNumber("ACC02");
        to.setBalance(BigDecimal.valueOf(500));

        when(accountRepository.findById("ACC01")).thenReturn(Optional.of(from));
        when(accountRepository.findById("ACC02")).thenReturn(Optional.of(to));

        TransferRequest request = new TransferRequest();

        request.setFromAccount("ACC01");
        request.setToAccount("ACC02");
        request.setAmount(BigDecimal.valueOf(400));

        assertThrows(BadRequestException.class,()->accountService.moneyTransfer(request));
    }
}
