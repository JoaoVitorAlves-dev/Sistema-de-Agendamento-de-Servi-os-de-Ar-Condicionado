package com.example.arcondicionado.dto.request;

import com.example.arcondicionado.domain.enums.TipoServico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ServicoRequest(
        @NotBlank String nome,
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal valor,
        @NotNull TipoServico tipoServico
) {
}
