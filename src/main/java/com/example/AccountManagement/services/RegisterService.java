package com.example.AccountManagement.services;

import com.example.AccountManagement.dtos.UserRequest;
import com.example.AccountManagement.models.Role;
import com.example.AccountManagement.models.User;
import com.example.AccountManagement.repositories.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    public void register(UserRequest userRequest) {

        if (userRepo.findByEmail(userRequest.getEmail()).isEmpty()){
            throw new IllegalArgumentException("email already exist!!");
        }

        User user = new User();
        user.setFirstname(userRequest.getFirstname());
        user.setLastname(userRequest.getLastname());
        user.setEmail(userRequest.getEmail());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setRole(Set.of(Role.ADMIN));

        userRepo.save(user);
    }
}
