package com.example.arcondicionado.dto.response;

import com.example.arcondicionado.domain.enums.TipoServico;

import java.math.BigDecimal;

public record ServicoResponse(
        String nome,
        String descricao,
        BigDecimal valor,
        TipoServico tipoServico
) {
}
