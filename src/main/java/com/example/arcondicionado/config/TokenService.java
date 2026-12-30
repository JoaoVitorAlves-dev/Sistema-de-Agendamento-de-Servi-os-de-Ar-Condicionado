package com.example.arcondicionado.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class TokenService {

    @Value("${jwt.string.secret.key.token.service}")
    private String secret;

    @Value("${jwt.string.expiration.token.service}")
    private Long expiration;

    public SecretKey extrairChave() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String gerarToken(String email) {
        return Jwts.builder()
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .issuedAt(new Date())
                .signWith(extrairChave())
                .subject(email)
                .compact();
    }

    public String validarToken(String token) {
        return Jwts.parser()
                .verifyWith(extrairChave())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

}
