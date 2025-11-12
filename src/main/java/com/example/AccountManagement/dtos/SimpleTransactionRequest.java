package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.DecimalMin;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SimpleTransactionRequest {
    private String accountNumber;
    private TransactionType type;
    private BigDecimal amount;
    private String description;

    // Champs nécessaires pour le Paiement de Facture (peuvent être null pour Dépôt/Retrait)
    private String beneficiaryName;
    private String beneficiaryIban; // Ou un identifiant de fournisseur
}
