package com.example.arcondicionado.dto.response;

import java.time.LocalDateTime;

public record NotificacaoResponse(
        String mensagem,
        LocalDateTime dataEnvio,
        String canal,
        Boolean enviada
) {
}
