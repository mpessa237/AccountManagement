package com.example.AccountManagement.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountId;
    private BigDecimal balance ;
    @Column(unique = true, nullable=false)
    private String accountNumber;
    @Enumerated(EnumType.STRING)
    private AccountType accountType;
    private String currency = "XAF";

    // Plafond maximum autorisé pour les débits (retrait, virement, paiement) par jour.
    private BigDecimal dailyTransactionLimit = new BigDecimal("100000.00");

    //montant total deja debite aujourd'hui
    private BigDecimal dailyAmountSpent = BigDecimal.ZERO;

    // Date du dernier calcul de dailyAmountSpent (pour savoir quand réinitialiser le compteur).
    private LocalDate lastSpentRestDate = LocalDate.now();

    @Column(nullable = false)
    private boolean active = true;

    @CreationTimestamp
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "account",cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();



}
