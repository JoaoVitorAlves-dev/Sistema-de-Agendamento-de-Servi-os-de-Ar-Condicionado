package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Equipamento;
import com.example.arcondicionado.dto.request.EquipamentoRequest;
import com.example.arcondicionado.dto.response.EquipamentoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EquipamentoMapper {

    public Equipamento toEntity(EquipamentoRequest request) {
        Equipamento equipamento = new Equipamento();
        equipamento.setBtus(request.btus());
        equipamento.setMarca(request.marca());
        equipamento.setModelo(request.modelo());
        equipamento.setTipo(request.tipo());
        return equipamento;
    }

    public EquipamentoResponse toDTO(Equipamento equipamento) {
        return new EquipamentoResponse(equipamento.getMarca(), equipamento.getModelo(), equipamento.getBtus(), equipamento.getTipo());
    }

}
