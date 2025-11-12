package com.example.AccountManagement.exception;

public class AccountNotFoundException extends RuntimeException{
    public AccountNotFoundException(String message){
        super(String.valueOf(message));
    }
}
