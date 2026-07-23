package com.monika.JWTAuthentication.service;

import com.monika.JWTAuthentication.dto.AuthResponse;
import com.monika.JWTAuthentication.dto.LoginRequest;
import com.monika.JWTAuthentication.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
