package com.example.medical.controller;

import com.example.medical.dto.LoginRequest;
import com.example.medical.dto.RegisterRequest;
import com.example.medical.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request,
                        HttpSession session) {

        return authService.login(request, session);
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        return authService.logout(session);
    }
}