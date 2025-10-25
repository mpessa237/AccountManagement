package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.mappers.ClientMapper;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.repositories.ClientRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepo clientRepo;
    private final ClientMapper clientMapper;


    public ClientResponse create(ClientRequest clientRequest){
        Client client = clientMapper.toEntity(clientRequest);
        Client savedClient = clientRepo.save(client);
        return clientMapper.toDto(savedClient);

    }
}
