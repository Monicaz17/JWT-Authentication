package com.monika.JWTAuthentication.service.impl;

import com.monika.JWTAuthentication.dto.AuthResponse;
import com.monika.JWTAuthentication.dto.LoginRequest;
import com.monika.JWTAuthentication.dto.RegisterRequest;
import com.monika.JWTAuthentication.entity.User;
import com.monika.JWTAuthentication.enums.Role;
import com.monika.JWTAuthentication.exception.EmailAlreadyExistsException;
import com.monika.JWTAuthentication.repository.UserRepository;
import com.monika.JWTAuthentication.service.AuthService;
import com.monika.JWTAuthentication.service.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.SQLOutput;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public String register(RegisterRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        System.out.println(user.getPassword());
        userRepository.save(user);

        return "User Registered Successfully";
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(
                request.getEmail(), request.getPassword()
        ));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not Found"));

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(token);
    }

}
