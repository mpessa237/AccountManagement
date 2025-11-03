package com.example.AccountManagement.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(Long message){
        super(String.valueOf(message));
    }
}
