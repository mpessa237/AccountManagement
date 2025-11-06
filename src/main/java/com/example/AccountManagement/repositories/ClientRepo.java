package com.example.AccountManagement.repositories;

import com.example.AccountManagement.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepo extends JpaRepository<Client,Long> {
    boolean findByEmail(String email);
}
