package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {
    private Long transactionId;
    private TransactionType type;

    // Réfère au compte du client qui consulte l'historique
    private String accountAccountNumber;

    // Compte cible (pour les virements) ou information du bénéficiaire (pour les paiements)
    private String targetAccountNumber;

    private BigDecimal amount;
    private Instant transactionDate;
    private String description;

    private String beneficiaryName;
    private String beneficiaryIban;

    private String status;
}
