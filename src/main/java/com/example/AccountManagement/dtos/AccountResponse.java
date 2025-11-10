package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.AccountType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponse {
    private Long accountId;
    private BigDecimal balance ;
    private String accountNumber;
    private AccountType accountType;
    private String currency;

    private Boolean isDefaultAccount;

    private ClientSimple client;

    private Instant createdAt;
    private Instant updatedAt;
}
