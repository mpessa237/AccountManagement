package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.mappers.AccountMapper;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.AccountType;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.repositories.AccountRepo;
import com.example.AccountManagement.repositories.ClientRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepo accountRepo;
    private final ClientRepo clientRepo;
    private final AccountMapper accountMapper;

    @Transactional
    public Account createDefaultAccount(Client client){
        Account account = new Account();
        account.setClient(client);
        account.setBalance(BigDecimal.ZERO);
        account.setAccountType(AccountType.CURRENT);
        account.setCurrency("EUR");
        account.setAccountNumber(generateUniqueAccountNumber());
        return accountRepo.save(account);
    }

    @Transactional
    public AccountResponse createAccountForExistingClient(AccountRequest accountRequest,Long userId){

        Client client = clientRepo.findById(userId)
                .orElseThrow(()-> new EntityNotFoundException("client not found!!"));

        Account newAccount = accountMapper.toEntity(accountRequest);

        newAccount.setClient(client);
        newAccount.setAccountNumber(generateUniqueAccountNumber());

        // S'assurer que le solde n'est pas négatif à la création
        if (accountRequest.getBalance() == null || accountRequest.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            newAccount.setBalance(BigDecimal.ZERO);
        }

        Account savedAccount = accountRepo.save(newAccount);

        AccountResponse response = accountMapper.toDto(savedAccount);
        response.setIsDefaultAccount(false);

        return response;
    }

    public String generateUniqueAccountNumber(){
        return "BANK" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
}
