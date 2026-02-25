package com.bank.account_service.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class TransferResponse {

    private String fromAccount;
    private String toAccount;
    private String status;
    private String message;
}
