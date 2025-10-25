package com.example.AccountManagement.dtos;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientResponse {
    private Long clientId;
    private String firstname;
    private String lastname;
    private String address;
    private String phoneNumber;
    private String email;

    private Instant createdAt;
    private Instant updatedAt;
}
