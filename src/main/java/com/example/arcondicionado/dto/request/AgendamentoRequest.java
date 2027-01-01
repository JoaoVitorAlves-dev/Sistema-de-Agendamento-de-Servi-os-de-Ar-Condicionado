package com.example.arcondicionado.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AgendamentoRequest(
        @NotNull Long clienteId,
        @NotNull Long tecnicoId,
        @NotNull LocalDate data,
        @NotNull LocalTime horario,
        @NotBlank String endereco,
        @NotBlank String observacao,
        @NotNull Long equipamentoId,
        @NotNull Long servicoId,
        @NotNull Long pagamentoId,
        @NotNull Long notificacaoId
        ) {
}
