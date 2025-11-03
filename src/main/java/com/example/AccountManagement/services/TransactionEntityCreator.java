package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.TransactionRequest;
import com.example.AccountManagement.mappers.TransactionMapper;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.StatusTransactions; // Assurez-vous d'avoir cet Enum
import com.example.AccountManagement.models.Transaction;
import com.example.AccountManagement.models.TransactionType;
import com.example.AccountManagement.repositories.TransactionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class TransactionEntityCreator {

    private final TransactionRepo transactionRepo;
    private final TransactionMapper transactionMapper;

    public Transaction createAndSave(
        TransactionRequest request, 
        TransactionType type, 
        Account sourceAccount, 
        Account targetAccount
    ) {
        // Utilisation du mapper pour les données de base (amount, description)
        Transaction transaction = transactionMapper.toEntity(request);
        
        // Complète avec les données métier
        transaction.setTransactionType(type);
        transaction.setAccount(sourceAccount);
        transaction.setTargetAccount(targetAccount);
        // Note: Assurez-vous d'avoir setDescription sur votre DTO et Entité si vous voulez l'inclure.
        
        // Données générées par le système
        transaction.setReference(UUID.randomUUID().toString());
        transaction.setStatusTransactions(StatusTransactions.COMPLETED); 
        
        return transactionRepo.save(transaction);
    }
}