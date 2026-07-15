package com.example.service;


import com.example.dto.AuthResponse;
import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;

public interface UserService {

    String register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

}
