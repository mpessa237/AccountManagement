package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.dtos.TransferRequest;
import com.example.AccountManagement.exception.AccountNotFoundException;
import com.example.AccountManagement.mappers.AccountMapper;
import com.example.AccountManagement.models.*;
import com.example.AccountManagement.repositories.AccountRepo;
import com.example.AccountManagement.repositories.ClientRepo;
import com.example.AccountManagement.repositories.TransactionRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepo accountRepo;
    private final ClientRepo clientRepo;
    private final AccountMapper accountMapper;
    private final TransactionRepo transactionRepo;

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


    @Transactional
    public List<AccountResponse> getClientAccounts(Long userId) {

        // 1. Validation de l'existence du client
        Client client = clientRepo.findById(userId)
                // 💡 AMÉLIORATION : Utilisation d'une exception spécifique pour le service
                .orElseThrow(() -> new EntityNotFoundException("Client non trouvé avec ID: " + userId));

        // 2. Récupération de l'ID du compte par défaut (si stocké dans l'entité Client)
        // Long defaultAccountId = client.getDefaultAccountId(); // Nécessite un champ dans Client.java

        // 3. Récupération des comptes (En utilisant le nom corrigé si besoin)
        List<Account> accounts = accountRepo.findByClientUserId(userId);

        // 4. Mapping et logique de compte par défaut
        return accounts.stream()
                .map(account -> {
                    AccountResponse dto = accountMapper.toDto(account);

                    // 💡 AMÉLIORATION : Logique pour isDefaultAccount
                /*
                if (defaultAccountId != null && account.getAccountId().equals(defaultAccountId)) {
                    dto.setIsDefaultAccount(true);
                } else {
                    dto.setIsDefaultAccount(false);
                }
                */

                    // Si la logique ci-dessus n'est pas implémentée, la ligne suivante suffit:
                    dto.setIsDefaultAccount(false);

                    return dto;
                })
                .collect(Collectors.toList());
    }

}

