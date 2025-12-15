package com.sanzhar.taskmanagement.service;

import com.sanzhar.taskmanagement.dto.AuthRequest;
import com.sanzhar.taskmanagement.dto.AuthResponse;

public interface AuthService {

    AuthResponse register(AuthRequest request);

    AuthResponse login(AuthRequest request);
}
