package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Tecnico;
import com.example.arcondicionado.dto.request.TecnicoRequest;
import com.example.arcondicionado.dto.response.TecnicoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TecnicoMapper {

    public Tecnico toEntity(TecnicoRequest req) {
        Tecnico tecnico = new Tecnico();
        tecnico.setEmail(req.email());
        tecnico.setNome(req.nome());
        tecnico.setPassword(req.password());
        tecnico.setTelefone(req.telefone());
        return tecnico;
    }

    public TecnicoResponse toDTO(Tecnico tecnico) {
        return new TecnicoResponse(
                tecnico.getNome(), tecnico.getTelefone(), tecnico.getEmail(), tecnico.getRole(),
                tecnico.getAtivo()
        );
    }

}
