package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponse> save(@RequestBody ClientRequest clientRequest){
        ClientResponse clientResponse = clientService.create(clientRequest);
        return new ResponseEntity<>(clientResponse, HttpStatus.CREATED);
    }
}
