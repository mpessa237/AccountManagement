package com.example.AccountManagement.dtos;

import com.example.AccountManagement.models.Role;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientResponse {
    private Long userId;
    private String firstname;
    private String lastname;
    private String address;
    private String phoneNumber;
    private String email;
    private String cin;

    private Set<Role> roles;

    private Long defaultAccountId;

    private Instant createdAt;
    private Instant updatedAt;
}
