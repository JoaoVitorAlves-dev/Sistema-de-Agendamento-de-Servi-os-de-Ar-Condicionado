package com.example.arcondicionado.dto.request;

import com.example.arcondicionado.domain.enums.FormaPagamento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoRequest(
        @NotNull @Positive BigDecimal valor,
        @NotNull LocalDateTime dataPagamento,
        @NotNull FormaPagamento forma
        ) {
}
