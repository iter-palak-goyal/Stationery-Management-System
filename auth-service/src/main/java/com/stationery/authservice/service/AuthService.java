package com.stationery.authservice.service;

import com.stationery.authservice.dto.AuthResponse;
import com.stationery.authservice.dto.LoginRequest;
import com.stationery.authservice.dto.RegisterRequest;
import com.stationery.authservice.dto.UserDto;

import java.util.List;

/**
 * Auth Service interface.
 * Defines all authentication operations.
 */
public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserDto getUserById(Long id);

    List<UserDto> getAllUsers();
}