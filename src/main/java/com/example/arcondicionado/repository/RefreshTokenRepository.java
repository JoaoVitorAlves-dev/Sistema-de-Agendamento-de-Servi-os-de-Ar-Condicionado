package com.example.arcondicionado.repository;

import com.example.arcondicionado.domain.entity.Cliente;
import com.example.arcondicionado.domain.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    void deleteByCliente(Cliente cliente);

    Optional<RefreshToken> findByToken(String token);
}
