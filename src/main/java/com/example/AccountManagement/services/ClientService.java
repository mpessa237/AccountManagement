package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.mappers.ClientMapper;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.models.Role;
import com.example.AccountManagement.repositories.ClientRepo;
import jakarta.persistence.EntityExistsException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepo clientRepo;
    private final ClientMapper clientMapper;
    private final PasswordEncoder passwordEncoder;
    private final AccountService accountService;

    @Transactional
    public ClientResponse registerClient(ClientRequest clientRequest){

        if (clientRepo.findByEmail(clientRequest.getEmail()).isPresent()){
            throw new EntityExistsException("L'email " + clientRequest.getEmail() + " est deja utilise");
        }

        Client client = clientMapper.toEntity(clientRequest);

        client.setPassword(passwordEncoder.encode(clientRequest.getPassword()));

        client.setRole(Set.of(Role.CLIENT));

        Client savedClient = clientRepo.save(client);

        Account defaultAccount = accountService.createDefaultAccount(savedClient);

        ClientResponse clientResponse = clientMapper.toDto(savedClient);
        clientResponse.setDefaultAccountId(defaultAccount.getAccountId());
        clientResponse.setRoles(savedClient.getRole());

        return clientResponse;
    }
}
