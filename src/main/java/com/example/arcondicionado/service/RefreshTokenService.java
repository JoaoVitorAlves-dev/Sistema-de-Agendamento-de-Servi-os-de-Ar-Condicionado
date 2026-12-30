package com.example.arcondicionado.service;

import com.example.arcondicionado.domain.entity.Cliente;
import com.example.arcondicionado.domain.entity.RefreshToken;
import com.example.arcondicionado.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class RefreshTokenService {

    @Value("${refresh.token.expiration}")
    private Long expiration;

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    @Transactional
    public RefreshToken criar(Cliente cliente) {
        refreshTokenRepository.deleteByCliente(cliente);

        RefreshToken rt = new RefreshToken();
        rt.setCliente(cliente);
        rt.setExpiraEm(Instant.now().plus(expiration, ChronoUnit.DAYS));
        rt.setToken(UUID.randomUUID().toString());

        return refreshTokenRepository.save(rt);
    }

    @Transactional
    public RefreshToken validarERotacionar(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (refreshToken.getExpiraEm().isBefore(Instant.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        return criar(refreshToken.getCliente());
    }

    @Transactional
    public void deletarPorToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        refreshTokenRepository.delete(refreshToken);
    }

}
