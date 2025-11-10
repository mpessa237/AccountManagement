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

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/register")
    public ResponseEntity<ClientResponse> save(@Valid @RequestBody ClientRequest clientRequest){
        ClientResponse response = clientService.registerClient(clientRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
