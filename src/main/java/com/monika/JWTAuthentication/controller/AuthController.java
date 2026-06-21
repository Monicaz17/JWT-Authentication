package com.monika.JWTAuthentication.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/auth")
public class AuthController {

    @GetMapping("/register")
    public String register(){
        return "Registration Successful";
    }

    @GetMapping("/login")
    public String login(){
        return "login Successful";
    }
}
