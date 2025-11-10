package com.example.AccountManagement.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientSimple {
    private Long userId;
    private String firstname;
    private String lastname;
    private String email;
}
