package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.TransactionRequest;
import com.example.AccountManagement.models.TransactionType; // Votre Enum
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component // Indique à Spring de la créer et de l'injecter
public class TransactionValidator {

    public TransactionType validateAndParse(TransactionRequest request) {
        
        // 1. Validation du Montant de base
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant doit être un nombre positif.");
        }
        
        // 2. Conversion du type (inclut la vérification de validité)
        TransactionType type;
        try {
            // Utilise votre champ transactionType
            type = TransactionType.valueOf(request.getTransactionType().toUpperCase()); 
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Type de transaction non valide : " + request.getTransactionType());
        }

        // 3. Validation Contextuelle
        validateContextualRules(request, type);
        
        return type;
    }

    private void validateContextualRules(TransactionRequest request, TransactionType type) {
        
        Long targetId = request.getTargetAccountId();
        
        // Règle spécifique au Virement (TRANSFER)
        if (type.equals(TransactionType.TRANSFER)) { // Utilisez votre ENUM 'TRANSFER'
            
            // Règle 1: Compte cible obligatoire
            if (targetId == null) {
                throw new IllegalArgumentException("Le compte de destination est obligatoire pour un virement.");
            }
            // Règle 2: Interdiction du virement sur soi-même
            if (request.getAccountId().equals(targetId)) {
                throw new IllegalArgumentException("Le compte source et le compte de destination doivent être différents.");
            }
        
        // Règle pour les types sans compte cible (DEPOSIT, WITHDRAWAL, PAYMENT)
        } else if (type.equals(TransactionType.DEPOSIT) || type.equals(TransactionType.WITHDRAWAL) || type.equals(TransactionType.PAYMENT)) {
            if (targetId != null) {
                throw new IllegalArgumentException("Un compte de destination n'est pas autorisé pour ce type de transaction.");
            }
        }
    }
}