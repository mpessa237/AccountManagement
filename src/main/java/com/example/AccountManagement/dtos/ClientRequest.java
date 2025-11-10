package com.example.AccountManagement.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientRequest {
    private String firstname;
    private String lastname;
    private String address;
    private String phoneNumber;
    private String email;
    private String password;
    private String cin;
}
