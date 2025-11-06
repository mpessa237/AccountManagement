package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.LoginRequest;
import com.example.AccountManagement.dtos.LoginResponse;
import com.example.AccountManagement.dtos.UserRequest;
import com.example.AccountManagement.services.LoginService;
import com.example.AccountManagement.services.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthenticationController {
    private final RegisterService registerService;
    private final LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<String> save(@RequestBody UserRequest userRequest){
        registerService.register(userRequest);
        return ResponseEntity.ok("user registry successfully!!");
    }

    @PostMapping("/authenticate")
    public ResponseEntity<LoginResponse> authenticate(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse = loginService.authenticate(loginRequest);
        return new ResponseEntity<>(loginResponse, HttpStatus.OK);
    }
}
