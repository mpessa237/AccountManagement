package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.TransactionRequest;
import com.example.AccountManagement.dtos.TransactionResponse;
import com.example.AccountManagement.exception.AccountNotFoundException;
import com.example.AccountManagement.exception.InsufficientBalanceException;
import com.example.AccountManagement.mappers.TransactionMapper;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.Transaction;
import com.example.AccountManagement.models.TransactionType;
import com.example.AccountManagement.repositories.AccountRepo;
import com.example.AccountManagement.repositories.TransactionRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepo transactionRepo;
    private final AccountRepo accountRepo;
    private final TransactionMapper transactionMapper;
    private final TransactionEntityCreator entityCreator;
    private final TransactionValidator validator;


    @Transactional(rollbackFor = {Exception.class})
    public TransactionResponse processTransaction(TransactionRequest transactionRequest) {

        TransactionType type = validator.validateAndParse(transactionRequest);
        BigDecimal amount = transactionRequest.getAmount();

        Account sourceAccount = accountRepo.findById(transactionRequest.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(transactionRequest.getAccountId()));

        Transaction transaction = executeTransactionLogic(type, transactionRequest, sourceAccount);

        return transactionMapper.toDto(transaction);

    }

    private Transaction executeTransactionLogic(TransactionType type, TransactionRequest transactionRequest, Account sourceAccount) {
        BigDecimal amount = transactionRequest.getAmount();
        Account targetAccount = null;

        switch (type) {
            //credit
            case DEPOSIT:
                sourceAccount.setBalance(sourceAccount.getBalance().add(amount));
                break;
            //depit
            case WITHDRAWAL:
            case PAYMENT:
                checkSufficientBalance(sourceAccount, amount);
                sourceAccount.setBalance(sourceAccount.getBalance().subtract(amount));
                break;
            //debit + credit
            case TRANSFER:
                targetAccount = accountRepo.findById(transactionRequest.getTargetAccountId())
                        .orElseThrow(() -> new AccountNotFoundException(transactionRequest.getAccountId()));

                checkSufficientBalance(sourceAccount, amount);

                //debit du compte
                sourceAccount.setBalance(sourceAccount.getBalance().subtract(amount));

                //credit du compte source
                targetAccount.setBalance(targetAccount.getBalance().add(amount));

                accountRepo.save(targetAccount);
                break;
            default:
                throw new IllegalStateException("transactionType is unknown");

        }
        accountRepo.save(sourceAccount);

        return entityCreator.createAndSave(transactionRequest, type, sourceAccount, targetAccount);
    }

    private void checkSufficientBalance(Account account, BigDecimal requiredAmount) {
        if (account.getBalance().compareTo(requiredAmount) < 0) {
            throw new InsufficientBalanceException(
                    String.format("Solde insuffisant (%.2f) sur le compte ID: %d. Montant requis : %.2f",
                            account.getBalance(),
                            account.getAccountId(),
                            requiredAmount)
            );
        }
    }

    public TransactionResponse getTransactionById(Long transactionId){
        Transaction transaction = transactionRepo.findById(transactionId)
                .orElseThrow(()->new EntityNotFoundException("transaction not found!!"));

        return transactionMapper.toDto(transaction);
    }

    public List<TransactionResponse> getAllTransactions(){
        List<Transaction> transactions = transactionRepo.findAll();

        return transactions.stream()
                .map(transactionMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<TransactionResponse> getAccountHistory(Long accountId){
        if (!accountRepo.existsById(accountId)){
            throw new AccountNotFoundException(accountId);
        }

        List<Transaction> transactions = transactionRepo
                .findByAccount_AccountIdOrTargetAccount_AccountIdOrderByDateTransactionDesc(accountId,accountId);

        return transactions.stream()
                .map(transactionMapper::toDto)
                .collect(Collectors.toList());
    }


    public Transaction updateTransaction(Transaction transaction, Long transactionId) {
        Optional<Transaction> transactionOptional = transactionRepo.findById(transactionId);

        if (transactionOptional.isEmpty()) {
            throw new EntityNotFoundException("transaction not found!!");
        }

        if (transaction.getAmount() != null)
            transactionOptional.get().setAmount(transaction.getAmount());
        if (transaction.getTransactionType() != null)
            transactionOptional.get().setTransactionType(transaction.getTransactionType());

        return this.transactionRepo.saveAndFlush(transactionOptional.get());
    }

    public void softDelete(Long transactionId) {
        Transaction transaction = transactionRepo.findById(transactionId)
                .orElseThrow(() -> new NoSuchElementException("transaction not found!!"));

        if (!transaction.isActive()) {
            throw new IllegalStateException("this transaction is already inactive.");
        }
        transaction.setActive(false);
        transactionRepo.saveAndFlush(transaction);
    }

    public void reactivate(Long transactionId){
        Transaction transaction = transactionRepo.findById(transactionId)
                .orElseThrow(()-> new NoSuchElementException("transaction not found!!"));

        if (transaction.isActive()){
            throw new IllegalStateException("transaction with ID" +transactionId);
        }
        transaction.setActive(true);
        transactionRepo.saveAndFlush(transaction);
    }

}
