package com.example.AccountManagement.repositories;

import com.example.AccountManagement.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction,Long> {
    List<Transaction> findByAccount_AccountIdOrTargetAccount_AccountIdOrderByDateTransactionDesc(
            Long accountId,
            Long targetAccountId
    );
}
