package com.example.Assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Assignment.controller.entity.User;
import com.example.Assignment.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody User user){

        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user){

        return service.login(user.getUsername(),user.getPassword());
    }
}