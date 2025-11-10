package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.LoginRequest;
import com.example.AccountManagement.dtos.LoginResponse;
import com.example.AccountManagement.dtos.UserRequest;
import com.example.AccountManagement.services.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", originPatterns = "http://localhost:56107")
@RequestMapping("/api/auth")
public class AuthenticationController {

    private final LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticate(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = loginService.authenticate(loginRequest);
        return new ResponseEntity<>(loginResponse, HttpStatus.OK);
    }
}
