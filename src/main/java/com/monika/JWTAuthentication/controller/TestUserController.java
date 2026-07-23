package com.monika.JWTAuthentication.controller;

import com.monika.JWTAuthentication.entity.User;
import com.monika.JWTAuthentication.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestUserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/user")
    public User saveUser(@RequestBody User user){
        return userRepository.save(user);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello! JWT Authentication Successful";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "User endpoint - accessible by USER and ADMIN";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Admin endpoint - accessible only by ADMIN";
    }

}
