package com.example.springaop.controller;

import com.example.springaop.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

/// Object Naming
    private final UserService userService;

/// Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

/// Get:-  http://localhost:8080/register

    @GetMapping("/register")
    public String register() {

//  returns the service method registerUser
        return userService.registerUser("John");
    }
}