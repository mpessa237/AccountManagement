package com.example.AccountManagement.mappers;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.dtos.ClientSimple;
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
        client.setCin(clientRequest.getCin());
        client.setPassword(clientRequest.getPassword());

        return client;
    }

    public ClientResponse toDto(Client client){
        ClientResponse clientResponse = new ClientResponse();
        clientResponse.setUserId(client.getUserId());
        clientResponse.setFirstname(client.getFirstname());
        clientResponse.setLastname(client.getLastname());
        clientResponse.setAddress(client.getAddress());
        clientResponse.setPhoneNumber(client.getPhoneNumber());
        clientResponse.setEmail(client.getEmail());
        clientResponse.setCin(client.getCin());
        clientResponse.setCreatedAt(client.getCreatedAt());
        clientResponse.setUpdatedAt(client.getUpdatedAt());

       // clientResponse.setRoles(client.getRole());

        return clientResponse;
    }

    public ClientSimple toSimpleDto(Client client){

        ClientSimple dto = new ClientSimple();
        dto.setFirstname(client.getFirstname());
        dto.setLastname(client.getLastname());
        dto.setEmail(client.getEmail());
        dto.setUserId(client.getUserId());

        return dto;

    }
}
