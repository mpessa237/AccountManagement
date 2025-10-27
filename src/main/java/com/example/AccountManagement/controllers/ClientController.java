package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.services.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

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

    @GetMapping
    public ResponseEntity<List<ClientResponse>> getAllClients(){

        List<ClientResponse> clientResponseList = clientService.getAllClients();
        return new ResponseEntity<>(clientResponseList,HttpStatus.OK);
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<ClientResponse> getClientById(@PathVariable Long clientId){
        ClientResponse clientResponse = clientService.getClientById(clientId);
        return new ResponseEntity<>(clientResponse,HttpStatus.OK);
    }

    @PatchMapping("/{clientId}")
    public ResponseEntity<Client> updateClient(@RequestBody Client client,@PathVariable Long clientId){

        return ResponseEntity.ok(this.clientService.updateClient(client, clientId));
    }

    @PutMapping("/{clientId}/reactivate")
    public ResponseEntity<Void> reactivate(@PathVariable Long clientId){
        try {
            clientService.reactivate(clientId);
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

    @DeleteMapping("/{clientId}")
    public ResponseEntity<Void> softDelete(@PathVariable Long clientId){
        try {
            clientService.softDelete(clientId);
            return ResponseEntity.noContent().build();
        }
        catch (NoSuchElementException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch (IllegalStateException e){
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
}
