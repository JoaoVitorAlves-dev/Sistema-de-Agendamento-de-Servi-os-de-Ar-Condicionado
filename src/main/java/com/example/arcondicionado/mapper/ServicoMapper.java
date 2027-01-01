package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Servico;
import com.example.arcondicionado.dto.request.ServicoRequest;
import com.example.arcondicionado.dto.response.ServicoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ServicoMapper {

    public Servico toEntity(ServicoRequest request) {
        Servico servico = new Servico();
        servico.setDescricao(request.descricao());
        servico.setNome(request.nome());
        servico.setTipoServico(request.tipoServico());
        servico.setValor(request.valor());
        return servico;
    }

    public ServicoResponse toDTO(Servico servico) {
        return new ServicoResponse(
                servico.getNome(), servico.getDescricao(), servico.getValor(),
                servico.getTipoServico()
        );
    }

}
