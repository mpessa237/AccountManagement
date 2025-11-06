package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.models.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequest clientRequest){

        Client client = new Client();
        client.setFirstname(clientRequest.getFirstname());
        client.setLastname(clientRequest.getLastname());
        client.setAddress(clientRequest.getAddress());
        client.setPhoneNumber(clientRequest.getPhoneNumber());
        client.setEmail(clientRequest.getEmail());
        client.setPassword(clientRequest.getPassword());

        return client;
    }

    public ClientResponse toDto(Client client){
        ClientResponse clientResponse = new ClientResponse();
        clientResponse.setClientId(client.getClientId());
        clientResponse.setFirstname(client.getFirstname());
        clientResponse.setLastname(client.getLastname());
        clientResponse.setAddress(client.getAddress());
        clientResponse.setPhoneNumber(client.getPhoneNumber());
        clientResponse.setEmail(client.getEmail());
        clientResponse.setCreatedAt(client.getCreatedAt());
        clientResponse.setUpdatedAt(client.getUpdatedAt());

        return clientResponse;
    }
}
