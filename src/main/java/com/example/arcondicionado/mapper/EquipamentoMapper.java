package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Equipamento;
import com.example.arcondicionado.dto.request.EquipamentoRequest;
import com.example.arcondicionado.dto.response.EquipamentoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EquipamentoMapper {

    public Equipamento toEntity(EquipamentoRequest req) {
        Equipamento eq = new Equipamento();
        eq.setBtus(req.btus());
        eq.setMarca(req.marca());
        eq.setModelo(req.modelo());
        eq.setTipo(req.tipo());
        return eq;
    }

    public EquipamentoResponse toDTO(Equipamento eq) {
        return new EquipamentoResponse(eq.getMarca(), eq.getModelo(), eq.getBtus(), eq.getTipo());
    }

}
