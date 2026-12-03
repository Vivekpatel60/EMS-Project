package com.ems.login.dto;

public record AuthResponse(String message, String tokenType, String accessToken, long expiresInSeconds, UserInfo user) {
    public record UserInfo(Long id, String fullName, String email) {}
}
