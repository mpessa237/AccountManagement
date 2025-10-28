package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.TransactionRequest;
import com.example.AccountManagement.dtos.TransactionResponse;
import com.example.AccountManagement.models.Transaction;
import com.example.AccountManagement.models.TransactionType;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public Transaction toEntity(TransactionRequest transactionRequest){

        Transaction transaction = new Transaction();
        transaction.setAmountTransaction(transactionRequest.getAmountTransaction());
        transaction.setTransactionType(TransactionType.valueOf(transactionRequest.getTransactionType()));

        return transaction;
    }

    public TransactionResponse toDto(Transaction transaction){
        TransactionResponse transactionResponse = new TransactionResponse();
        transactionResponse.setTransactionId(transaction.getTransactionId());
        transactionResponse.setAmountTransaction(transaction.getAmountTransaction());
        transactionResponse.setReference(transaction.getReference());
        transactionResponse.setStatusTransactions(transaction.getStatusTransactions());
        transactionResponse.setDateTransaction(transaction.getDateTransaction());
        transactionResponse.setTransactionType(transaction.getTransactionType());

        return transactionResponse;
    }
}
