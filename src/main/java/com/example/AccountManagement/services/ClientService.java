package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.ClientRequest;
import com.example.AccountManagement.dtos.ClientResponse;
import com.example.AccountManagement.mappers.ClientMapper;
import com.example.AccountManagement.models.Client;
import com.example.AccountManagement.repositories.ClientRepo;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepo clientRepo;
    private final ClientMapper clientMapper;
    private final PasswordEncoder passwordEncoder;


    public ClientResponse create(ClientRequest clientRequest){

        if (clientRepo.findByEmail(clientRequest.getEmail())){
            throw new EntityNotFoundException("email already exist!");
        }
        Client client = clientMapper.toEntity(clientRequest);

        String encodedPassword = passwordEncoder.encode(client.getPassword());
        client.setPassword(encodedPassword);
        Client savedClient = clientRepo.save(client);
        return clientMapper.toDto(savedClient);

    }

    public List<ClientResponse> getAllClients(){
        List<Client> clients = clientRepo.findAll();

        return clients.stream()
                .map(clientMapper::toDto)
                .collect(Collectors.toList());
    }

    public ClientResponse getClientById(Long clientId){
        Client client = clientRepo.findById(clientId)
                .orElseThrow(()->new EntityNotFoundException("client not found with ID:!" +clientId));
        return clientMapper.toDto(client);
    }

    public Client updateClient(Client client,Long clientId){

        Optional<Client> clientOptional = clientRepo.findById(clientId);

        if (clientOptional.isEmpty()) {
            throw new EntityNotFoundException("client not found!!");
        }

        if (client.getFirstname()!=null)
            clientOptional.get().setFirstname(client.getFirstname());
        if (client.getLastname()!=null)
            clientOptional.get().setLastname(client.getLastname());
        if (client.getPhoneNumber()!=null)
            clientOptional.get().setPhoneNumber(client.getPhoneNumber());
        if (client.getAddress()!=null)
            clientOptional.get().setAddress(client.getAddress());
        if (client.getEmail()!=null)
            clientOptional.get().setEmail(client.getEmail());

        return this.clientRepo.saveAndFlush(clientOptional.get());
    }

    public void softDelete(Long clientId){
        Client client = clientRepo.findById(clientId)
                .orElseThrow(()-> new NoSuchElementException("account not found this ID:" +clientId));

        if (!client.isActive()){
            throw new IllegalStateException("This client is already inactive.");
        }
        client.setActive(false);
        clientRepo.saveAndFlush(client);
    }

    public void reactivate(Long clientId){
        Client client = clientRepo.findById(clientId)
                .orElseThrow(()-> new NoSuchElementException("client not found!!"));

        if (client.isActive()){
            throw new IllegalStateException("account with ID" + clientId + "is activate");
        }
        client.setActive(true);
        clientRepo.saveAndFlush(client);
    }


}
