package com.ems.login.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleStatus(ResponseStatusException ex) {
        return error(ex.getStatusCode().value(), ex.getReason());
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleCredentials(BadCredentialsException ex) { return error(401, "Invalid email or password"); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream().findFirst().map(e -> e.getField() + ": " + e.getDefaultMessage()).orElse("Invalid request");
        return error(400, message);
    }
    private ResponseEntity<Map<String,Object>> error(int status, String message) {
        Map<String,Object> body = new LinkedHashMap<>(); body.put("timestamp", LocalDateTime.now());
        body.put("status", status); body.put("error", HttpStatus.valueOf(status).getReasonPhrase()); body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}
