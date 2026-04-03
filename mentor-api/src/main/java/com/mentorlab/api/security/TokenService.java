package com.mentorlab.api.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    private final SecretKey key;
    private final long expirationMs;

    public TokenService(
            @Value("${mentorlab.jwt.secret}") String secret,
            @Value("${mentorlab.jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    public String createToken(String email, String role) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        return Jwts.builder()
                .subject(email)
                .claim("roles", List.of("ROLE_" + role.toUpperCase()))
                .issuedAt(now)
                .expiration(exp)
                .signWith(key)
                .compact();
    }
}
