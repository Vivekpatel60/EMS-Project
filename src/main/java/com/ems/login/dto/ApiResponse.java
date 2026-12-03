package com.ems.login.dto;

public record ApiResponse(boolean success, String message, Object data) {}
