package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.TransactionResponse;
import com.example.AccountManagement.models.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {


    public TransactionResponse toDto(Transaction transaction){

        TransactionResponse dto = new TransactionResponse();
        dto.setTransactionId(transaction.getTransactionId());
        dto.setType(transaction.getType());
        dto.setAmount(transaction.getAmount());
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setDescription(transaction.getDescription());
        dto.setStatus(transaction.getStatus().name());

        if (transaction.getTargetAccount()!=null){
            dto.setAccountAccountNumber(transaction.getAccount().getAccountNumber());
        }

        if (transaction.getTargetAccount()!=null){
            dto.setAccountAccountNumber(transaction.getAccount().getAccountNumber());
        }else {
            dto.setTargetAccountNumber(transaction.getBeneficiaryIban());
        }

        dto.setBeneficiaryName(transaction.getBeneficiaryName());
        dto.setBeneficiaryIban(transaction.getBeneficiaryIban());

        return dto;
    }
}
