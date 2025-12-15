package com.sanzhar.taskmanagement.service;

import com.sanzhar.taskmanagement.dto.AuthRequest;
import com.sanzhar.taskmanagement.dto.AuthResponse;
import com.sanzhar.taskmanagement.model.User;
import com.sanzhar.taskmanagement.repository.UserRepository;
import com.sanzhar.taskmanagement.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthResponse register(AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // <-- присваиваем роль

        userRepository.save(user);

        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token);
    }


    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        // Генерация JWT с ролью
        String token = JwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponse(token);
    }
}
