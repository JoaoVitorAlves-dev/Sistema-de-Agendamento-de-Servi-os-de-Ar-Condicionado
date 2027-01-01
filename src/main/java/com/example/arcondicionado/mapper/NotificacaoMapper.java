package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Notificacao;
import com.example.arcondicionado.dto.request.NotificacaoRequest;
import com.example.arcondicionado.dto.response.NotificacaoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class NotificacaoMapper {

    public Notificacao toEntity(NotificacaoRequest request) {
        Notificacao notificacao = new Notificacao();
        notificacao.setCanal(request.canal());
        notificacao.setDataEnvio(request.dataEnvio());
        notificacao.setMensagem(request.mensagem());
        return notificacao;
    }

    public NotificacaoResponse toDTO(Notificacao notificacao) {
        return new NotificacaoResponse(
                notificacao.getMensagem(), notificacao.getDataEnvio(), notificacao.getCanal(),
                notificacao.getEnviada()
        );
    }

}
