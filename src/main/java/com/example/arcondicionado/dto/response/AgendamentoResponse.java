package com.example.arcondicionado.dto.response;

import com.example.arcondicionado.domain.enums.StatusAgendamento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AgendamentoResponse(
        Long clienteId,
        Long tecnicoId,
        LocalDate data,
        LocalTime horario,
        String endereco,
        String observacao,
        StatusAgendamento status,
        Long equipamentoId,
        Long servicoId,
        Long pagamentoId,
        List<Long> notificacaoIds
) {
}
