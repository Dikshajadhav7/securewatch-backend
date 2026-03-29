package com.securewatch.service;

import com.securewatch.dto.LoginRequest;
import com.securewatch.dto.RegisterRequest;
import com.securewatch.model.User;
import com.securewatch.repository.UserRepository;
import com.securewatch.config.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;        // ✅ add this
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    public String login(LoginRequest request) {

        List<User> users = userRepository.findByUsername(request.getUsername());

        if (users.isEmpty()) {
            throw new RuntimeException("User not found");

        }

        User user = users.get(0);

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        System.out.println("Searching username: " + request.getUsername());
        System.out.println("Users found: " + users.size());
        return jwtUtil.generateToken(user.getUsername());
    }
    public void register(RegisterRequest request) {

        List<User> existingUsers = userRepository.findByUsername(request.getUsername());

        if (!existingUsers.isEmpty()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        userRepository.save(user);
    }
}