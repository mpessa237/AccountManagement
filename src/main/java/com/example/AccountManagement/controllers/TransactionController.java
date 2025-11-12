package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.SimpleTransactionRequest;
import com.example.AccountManagement.dtos.TransferRequest;
import com.example.AccountManagement.exception.UnauthorizedTransferException;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.models.TransactionType;
import com.example.AccountManagement.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;


    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@Valid @RequestBody TransferRequest request,
                                         @AuthenticationPrincipal UserDetails authenticatedClientDetails) throws UnauthorizedTransferException {
        if (!(authenticatedClientDetails instanceof Client)){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        Long currentUserId = ((Client) authenticatedClientDetails).getUserId();
        transactionService.transfer(request,currentUserId);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/deposit")
    public ResponseEntity<Void> makeDeposit(@Valid @RequestBody SimpleTransactionRequest request,
                                        @AuthenticationPrincipal UserDetails authenticatedClientDetails) throws UnauthorizedTransferException {
        if (!(authenticatedClientDetails instanceof Client)){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        Long currentUserId = ((Client) authenticatedClientDetails).getUserId();

        if (request.getType()!= TransactionType.DEPOSIT){
            throw new IllegalArgumentException("Le type de transaction doit être DEPOSIT.");
        }

        transactionService.deposit(request,currentUserId);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Void> makeWithdraw(@Valid @RequestBody SimpleTransactionRequest request,
                                             @AuthenticationPrincipal UserDetails authenticatedClientDetails) throws UnauthorizedTransferException {
        if (!(authenticatedClientDetails instanceof Client)){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        Long currentUserId = ((Client) authenticatedClientDetails).getUserId();

        if (request.getType() !=TransactionType.WITHDRAWAL){
            throw new IllegalArgumentException("Le type de transaction doit être WITHDRAWAL.");
        }

        transactionService.withdraw(request,currentUserId);
        return new ResponseEntity<>(HttpStatus.OK);

    }
}
