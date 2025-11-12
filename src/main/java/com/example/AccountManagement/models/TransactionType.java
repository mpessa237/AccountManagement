package com.example.AccountManagement.models;

public enum TransactionType {
    DEPOSIT,         // Dépôt (Crédit unique)
    WITHDRAWAL,      // Retrait (Débit unique)
    INTERNAL_TRANSFER, // Virement entre comptes du même client
    EXTERNAL_TRANSFER, // Virement vers un autre tiers/banque
    BILL_PAYMENT     // Paiement de facture
}
