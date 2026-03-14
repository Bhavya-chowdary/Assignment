package com.example.Assignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Assignment.controller.entity.User;
import com.example.Assignment.repository.UserRepository;
import com.example.Assignment.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    UserRepository repo;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtil jwt;

    public String register(User user){

        user.setPassword(encoder.encode(user.getPassword()));

        repo.save(user);

        return "User Registered";
    }

    public String login(String username,String password){

        User user=repo.findByUsername(username)
                .orElseThrow();

        if(encoder.matches(password,user.getPassword())){

            return jwt.generateToken(username);

        }

        throw new RuntimeException("Invalid credentials");

    }
}