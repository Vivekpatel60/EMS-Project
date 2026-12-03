package com.ems.login.controller;

import com.ems.login.dto.AuthResponse;
import com.ems.login.dto.LoginRequest;
import com.ems.login.dto.RegisterRequest;
import com.ems.login.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {
        var user = (com.ems.login.entity.AppUser) authentication.getPrincipal();
        return Map.of("id", user.getId(), "fullName", user.getFullName(), "email", user.getEmail());
    }
}
