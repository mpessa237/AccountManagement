package com.example.AccountManagement.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionReceiptDTO {
    private String receiptText;
    private TransactionResponse transactionDetails;
}
