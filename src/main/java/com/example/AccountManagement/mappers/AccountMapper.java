package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.AccountType;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public Account toEntity(AccountRequest accountRequest){
        Account account = new Account();
        account.setBalance(accountRequest.getBalance());
        account.setCurrency(accountRequest.getCurrency());
        account.setAccountType(accountRequest.getAccountType());

        return account;
    }

    public AccountResponse toDto(Account account){
        AccountResponse accountResponse = new AccountResponse();
        accountResponse.setAccountId(account.getAccountId());
        accountResponse.setAccountNumber(account.getAccountNumber());
        accountResponse.setBalance(account.getBalance());
        accountResponse.setAccountType(AccountType.valueOf(account.getAccountNumber()));
        accountResponse.setCurrency(account.getCurrency());
        accountResponse.setCreatedAt(account.getCreatedAt());
        accountResponse.setUpdatedAt(account.getUpdatedAt());

        return accountResponse;
    }
}
