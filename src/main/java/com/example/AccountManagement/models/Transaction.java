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
    private BigDecimal amountTransaction;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    @Column(unique = true,length = 50)
    private String reference;
    @Enumerated(EnumType.STRING)
    private StatusTransactions statusTransactions;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant dateTransaction;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

}
