package com.bank.account_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountRequest {

    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @NotBlank(message = "Account type is required")
    private String accountType;

    @NotNull(message = "initial balance is required")
    @PositiveOrZero(message = "Initial balance cannot be zero")
    private BigDecimal initialBalance;

    @NotBlank(message = "Currency is required")
    private String currency;
}
