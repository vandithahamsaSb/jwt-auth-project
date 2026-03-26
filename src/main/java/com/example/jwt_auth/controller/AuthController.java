package com.example.jwt_auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.jwt_auth.model.User;
import com.example.jwt_auth.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Register API
   
    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {

        // 🔐 Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);
        return "User registered successfully";
    }

    // ✅ Test API (optional)
    @GetMapping("/test")
    public String test() {
        return "Auth Controller Working 🚀";
    }
    
}