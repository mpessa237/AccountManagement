package com.example.AccountManagement.controllers;

import com.example.AccountManagement.dtos.UserRequest;
import com.example.AccountManagement.services.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class RegisterController {
    private final RegisterService registerService;

    @PostMapping("/register")
    public ResponseEntity<String> save(@RequestBody UserRequest userRequest){
        registerService.register(userRequest);
        return ResponseEntity.ok("registry successfully!!");
    }
}
