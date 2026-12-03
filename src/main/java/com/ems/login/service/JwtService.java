package com.ems.login.service;

import com.ems.login.entity.AppUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {
    @Value("${app.jwt.secret}") private String secret;
    @Value("${app.jwt.expiration-ms}") private long expirationMs;
    private SecretKey key() { return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
    public String generateToken(AppUser user) {
        Date now = new Date();
        return Jwts.builder().subject(user.getUsername()).issuedAt(now)
            .expiration(new Date(now.getTime() + expirationMs)).signWith(key()).compact();
    }
    public String extractUsername(String token) { return claims(token).getSubject(); }
    public boolean isTokenValid(String token, UserDetails user) {
        Claims claims = claims(token);
        return claims.getSubject().equalsIgnoreCase(user.getUsername()) && claims.getExpiration().after(new Date());
    }
    public long getExpirationSeconds() { return expirationMs / 1000; }
    private Claims claims(String token) { return Jwts.parser().verifyWith(key()).build().parseSignedClaims(token).getPayload(); }
}
