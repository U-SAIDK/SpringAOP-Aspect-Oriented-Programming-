package com.example.springaop.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

//    This method represents a business operation.
//    AOP will intercept calls to this method and execute
//    aspect methods before, after, and around it.
    public String registerUser(String name) {

        System.out.println("Inside registerUser() business logic");

        // Uncomment to test @AfterThrowing
        // throw new RuntimeException("Something went wrong!");

        return "User Registered : " + name;
    }
}