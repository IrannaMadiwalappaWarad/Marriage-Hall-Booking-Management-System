package com.example.marriagehall.controller;

import com.example.marriagehall.entity.User;
import com.example.marriagehall.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. Register New User (Always assigned role = "USER")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User request) {
        if (request.getFullName() == null || request.getFullName().isBlank() ||
            request.getUsername() == null || request.getUsername().isBlank() ||
            request.getPassword() == null || request.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Full name, username, and password are required."));
        }

        if (userRepository.existsByUsernameIgnoreCase(request.getUsername().trim())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "An account with this email/username already exists."));
        }

        User newUser = new User();
        newUser.setFullName(request.getFullName().trim());
        newUser.setUsername(request.getUsername().trim());
        newUser.setPassword(request.getPassword());
        newUser.setRole("USER");

        User saved = userRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "userId", saved.getUserId(),
                "name", saved.getFullName(),
                "username", saved.getUsername(),
                "role", saved.getRole()
        ));
    }

    // 2. Login (Supports both USER and ADMIN)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.getOrDefault("username", "").trim();
        String password = credentials.getOrDefault("password", "");
        String expectedRole = credentials.getOrDefault("role", "").trim();

        Optional<User> optUser = userRepository.findByUsernameIgnoreCase(username);
        if (optUser.isEmpty() || !optUser.get().getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid username or password."));
        }

        User user = optUser.get();
        if (!expectedRole.isEmpty() && !user.getRole().equalsIgnoreCase(expectedRole)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "Access denied for role: " + user.getRole()));
        }

        return ResponseEntity.ok(Map.of(
                "userId", user.getUserId(),
                "name", user.getFullName(),
                "username", user.getUsername(),
                "role", user.getRole()
        ));
    }
}