package com.example.AccountManagement.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    // 7. Informations de Suivi
    @Column(unique = true,length = 50)
    private String reference;
    @Enumerated(EnumType.STRING)
    private StatusTransactions statusTransactions;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant dateTransaction;

    @Column(nullable = false)
    private boolean active = true;


    // 4. Comptes Impliqués
    // Compte émetteur (pour les retraits/virements)
    // C'est le compte sur lequel la transaction a un impact direct (souvent l'émetteur/source)
    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    // 5. Compte Destinataire (pour les virements)
    // Optionnel, car un retrait ou dépôt n'a pas de compte 'cible'
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_account_id", nullable = true)
    private Account targetAccount;

}
