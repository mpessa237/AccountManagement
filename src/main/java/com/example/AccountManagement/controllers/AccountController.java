package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.services.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest accountRequest,
                                                         @AuthenticationPrincipal UserDetails authenticatedClientDetails){


        if (authenticatedClientDetails instanceof Client){

            Client authenticatedClient = (Client) authenticatedClientDetails;

            Long userId = authenticatedClient.getUserId();

            // Logique Métier
            AccountResponse response = accountService.createAccountForExistingClient(accountRequest, userId);

            return new ResponseEntity<>(response, HttpStatus.CREATED);

        }else {

            // Sécurité: Ce cas ne devrait pas arriver si l'Auth Guard fonctionne.
            // Il signale que l'utilisateur n'est pas un client valide.
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getClientAccounts(
            @AuthenticationPrincipal UserDetails authenticatedClientDetails
    ){
        if (!(authenticatedClientDetails instanceof Client)){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        Long userId = ((Client) authenticatedClientDetails).getUserId();

        List<AccountResponse> responses = accountService.getClientAccounts(userId);

        if (responses.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(responses,HttpStatus.CREATED);

    }
}
