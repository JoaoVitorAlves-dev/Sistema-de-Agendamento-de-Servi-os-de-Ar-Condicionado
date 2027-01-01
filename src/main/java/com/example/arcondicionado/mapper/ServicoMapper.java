package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Servico;
import com.example.arcondicionado.dto.request.ServicoRequest;
import com.example.arcondicionado.dto.response.ServicoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ServicoMapper {

    public Servico toEntity(ServicoRequest req) {
        Servico servico = new Servico();
        servico.setDescricao(req.descricao());
        servico.setNome(req.nome());
        servico.setTipoServico(req.tipoServico());
        servico.setValor(req.valor());
        return servico;
    }

    public ServicoResponse toDTO(Servico servico) {
        return new ServicoResponse(
                servico.getNome(), servico.getDescricao(), servico.getValor(),
                servico.getTipoServico()
        );
    }

}
