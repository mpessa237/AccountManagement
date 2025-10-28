package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequest {
    private BigDecimal amountTransaction;
    private String transactionType;

    private Long accountId;
}
