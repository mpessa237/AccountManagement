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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepo accountRepo;
    private final AccountMapper accountMapper;
    private final ClientRepo clientRepo;

    public AccountResponse createAccount(AccountRequest accountRequest){

        Client client = clientRepo.findById(accountRequest.getClientId())
                .orElseThrow(()-> new EntityNotFoundException("client not found!!"));

        if (accountRequest.getAccountType()== AccountType.SAVING && accountRequest.getBalance() < 10000){
            throw new RuntimeException("Solde minimal requis pour un compte épargne : 10 000 FCFA");
        }

        Account account = new Account();
        account.setBalance(accountRequest.getBalance());
        account.setCurrency(accountRequest.getCurrency());
        account.setAccountType(accountRequest.getAccountType());
        account.setClient(client);

        String prefix = (accountRequest.getAccountType() == AccountType.CURRENT) ? "CC" : "CE";
        String accountNumber = prefix + "-" + LocalDate.now().getYear() + "-" +
                UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        account.setAccountNumber(accountNumber);

        accountRepo.save(account);

        return accountMapper.toDto(account);

    }


    public List<AccountResponse> getAllAccounts(){
        List<Account> accounts = accountRepo.findAll();

        return accounts.stream()
                .map(accountMapper::toDto)
                .collect(Collectors.toList());
    }

    public AccountResponse getAccountById(Long accountId){
        Account account = accountRepo.findById(accountId)
                .orElseThrow(()-> new EntityNotFoundException("account not found!!"));
        return accountMapper.toDto(account);
    }

    public Account updateAccount(Account account,Long accountId){
        Optional<Account> accountOptional = accountRepo.findById(accountId);

        if (accountOptional.isEmpty()) {
            throw new EntityNotFoundException("account not found!!");
        }

        if (account.getBalance()!=null)
            accountOptional.get().setBalance(account.getBalance());
        if (account.getAccountType()!=null)
            accountOptional.get().setAccountType(account.getAccountType());

        return this.accountRepo.saveAndFlush(accountOptional.get());

    }



    public void softDelete(Long accountId){
        Account account = accountRepo.findById(accountId)
                .orElseThrow(()-> new NoSuchElementException("account not found this ID:" +accountId));

        if (!account.isActive()){
            throw new IllegalStateException("This account is already inactive.");
        }
        account.setActive(false);
        accountRepo.saveAndFlush(account);
    }

    @Transactional
    public void reactivate(Long accountId){
        Account account = accountRepo.findById(accountId)
                .orElseThrow(()-> new NoSuchElementException("account not found!"));

        if (account.isActive()){
            throw new IllegalStateException("account with ID" + accountId + "is activate");
        }
        account.setActive(true);
        accountRepo.saveAndFlush(account);
    }

}
