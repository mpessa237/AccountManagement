package com.example.AccountManagement.repositories;

import com.example.AccountManagement.models.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepo extends JpaRepository<Account,Long> {
    List<Account> findByClientUserId(Long userId);
    Optional<Account> findByAccountNumber(String accountNumber);
}
