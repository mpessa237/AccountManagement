package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.AccountRequest;
import com.example.AccountManagement.dtos.AccountResponse;
import com.example.AccountManagement.models.Account;
import com.example.AccountManagement.services.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> save(@RequestBody AccountRequest accountRequest){
        AccountResponse accountResponse = accountService.createAccount(accountRequest);
        return new ResponseEntity<>(accountResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts(){
        List<AccountResponse> accountResponseList = accountService.getAllAccounts();
        return new ResponseEntity<>(accountResponseList,HttpStatus.OK);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> getAccountById(@PathVariable Long accountId){
        AccountResponse accountResponse = accountService.getAccountById(accountId);
        return new ResponseEntity<>(accountResponse,HttpStatus.OK);
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<Account> update(@RequestBody Account account, @PathVariable Long accountId){
        return ResponseEntity.ok(this.accountService.updateAccount(account, accountId));
    }

    @PutMapping("/{accountId}/reactivate")
    public ResponseEntity<Void> reactivate(@PathVariable Long accountId){
        try {
            accountService.reactivate(accountId);
            return ResponseEntity.ok().build();
        }
        catch (NoSuchElementException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch (IllegalStateException e){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> softDeleteParent(@PathVariable Long accountId) {
        try {
            accountService.softDelete(accountId);
            return ResponseEntity.noContent().build(); // Succès
        } catch (NoSuchElementException e) {
            // 🔑 Intercepte l'exception du service et renvoie 404
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (IllegalStateException e) {
            // Intercepte l'exception "déjà inactif" et renvoie 409
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
}
