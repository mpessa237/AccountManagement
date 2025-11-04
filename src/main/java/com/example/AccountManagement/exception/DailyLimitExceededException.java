package com.example.AccountManagement.exception;

public class DailyLimitExceededException extends RuntimeException{
    public DailyLimitExceededException(String message){
        super(message);
    }
}
