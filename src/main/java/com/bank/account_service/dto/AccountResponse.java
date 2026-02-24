package com.bank.account_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AccountResponse {

    private String accountNumber;
    private String customerId;
    private String accountType;
    private BigDecimal balance;
    private String currency;
    private String status;

}
