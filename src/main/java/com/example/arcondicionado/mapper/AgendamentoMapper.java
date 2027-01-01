package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.*;
import com.example.arcondicionado.dto.request.AgendamentoRequest;
import com.example.arcondicionado.dto.response.AgendamentoResponse;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class AgendamentoMapper {

    public Agendamento toEntity(AgendamentoRequest request, Cliente cliente, Equipamento equipamento,
                                Pagamento pagamento, Servico servico, Tecnico tecnico, Notificacao notificacao) {
        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setData(request.data());
        agendamento.setEndereco(request.endereco());
        agendamento.setEquipamento(equipamento);
        agendamento.setHorario(request.horario());
        agendamento.setNotificacao(new ArrayList<>(List.of(notificacao)));
        agendamento.setObservacao(request.observacao());
        agendamento.setPagamento(pagamento);
        agendamento.setServico(servico);
        agendamento.setTecnico(tecnico);
        return agendamento;
    }

    public AgendamentoResponse toDTO(Agendamento agendamento) {
        return new AgendamentoResponse(agendamento.getCliente().getId(), agendamento.getTecnico().getId(), agendamento.getData(),
                agendamento.getHorario(), agendamento.getEndereco(), agendamento.getObservacao(), agendamento.getStatus(),
                agendamento.getEquipamento().getId(), agendamento.getServico().getId(), agendamento.getPagamento().getId(),
                agendamento.getNotificacao().stream().map(Notificacao::getId).toList());
    }

}
