package com.bank.account_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class TransferRequest {

    @NotNull(message = "From Acoount is required")
    private String fromAccount;

    @NotNull(message = "To Acoount is required")
    private String toAccount;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be Postive")
    private BigDecimal amount;

}
