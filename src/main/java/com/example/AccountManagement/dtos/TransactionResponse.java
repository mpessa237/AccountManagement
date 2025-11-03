package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.StatusTransactions;
import com.example.AccountManagement.models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {
    private Long transactionId;
    private BigDecimal amount;
    private TransactionType transactionType;
    private String reference;
    private StatusTransactions statusTransactions;
    private Instant dateTransaction;

    private Long accountId;
    private Long targetAccountId;
}
