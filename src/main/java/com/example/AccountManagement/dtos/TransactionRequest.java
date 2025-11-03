package com.example.AccountManagement.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequest {
    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01",message = "the amount is highest 0")
    private BigDecimal amount;
    @NotNull(message = "transactionType is required")
    private String transactionType;

    @NotNull(message = "accountId is required")
    private Long accountId;
    private Long targetAccountId;
}
