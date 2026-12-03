package com.ems.login.service;

import com.ems.login.dto.AuthResponse;
import com.ems.login.dto.LoginRequest;
import com.ems.login.dto.RegisterRequest;
import com.ems.login.entity.AppUser;
import com.ems.login.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    public AuthService(UserRepository users, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.users = users; this.passwordEncoder = passwordEncoder; this.authenticationManager = authenticationManager; this.jwtService = jwtService;
    }
    public AuthResponse register(RegisterRequest request) {
        String email = request.email().trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(email)) throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered");
        AppUser user = users.save(new AppUser(request.fullName().trim(), email, passwordEncoder.encode(request.password())));
        return response("Registration successful", user);
    }
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.email().trim().toLowerCase(), request.password()));
        AppUser user = users.findByEmailIgnoreCase(request.email().trim()).orElseThrow();
        return response("Login successful", user);
    }
    private AuthResponse response(String message, AppUser user) {
        return new AuthResponse(message, "Bearer", jwtService.generateToken(user), jwtService.getExpirationSeconds(),
            new AuthResponse.UserInfo(user.getId(), user.getFullName(), user.getEmail()));
    }
}
