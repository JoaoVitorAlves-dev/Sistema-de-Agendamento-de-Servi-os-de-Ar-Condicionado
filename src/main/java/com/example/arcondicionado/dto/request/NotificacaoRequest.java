package com.example.arcondicionado.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record NotificacaoRequest(
        @NotBlank String mensagem,
        @NotNull LocalDateTime dataEnvio,
        @NotBlank String canal
) {
}
