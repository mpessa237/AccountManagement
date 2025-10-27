package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.dtos.ClientSimple;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.AccountType;
import com.example.AccountManagement.models.Client;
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
        accountResponse.setAccountType(account.getAccountType());
        accountResponse.setCurrency(account.getCurrency());
        accountResponse.setCreatedAt(account.getCreatedAt());
        accountResponse.setUpdatedAt(account.getUpdatedAt());

        Client client = account.getClient();
        if (client !=null){
            ClientSimple clientSimple = new ClientSimple();
            clientSimple.setClientId(client.getClientId());
            clientSimple.setAddress(client.getAddress());
            clientSimple.setFirstname(client.getFirstname());
            clientSimple.setLastname(client.getLastname());
            clientSimple.setPhoneNumber(client.getPhoneNumber());
            clientSimple.setEmail(client.getEmail());
            accountResponse.setClient(clientSimple);

        }

        return accountResponse;
    }
}
