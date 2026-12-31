package com.example.arcondicionado.dto.response;

import com.example.arcondicionado.domain.enums.FormaPagamento;
import com.example.arcondicionado.domain.enums.StatusPagamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PagamentoResponse(
        BigDecimal valor,
        LocalDateTime dataPagamento,
        FormaPagamento forma,
        StatusPagamento status
) {
}
