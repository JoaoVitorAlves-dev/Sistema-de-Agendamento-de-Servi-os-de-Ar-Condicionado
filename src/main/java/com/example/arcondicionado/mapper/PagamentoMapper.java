package com.example.arcondicionado.mapper;

import com.example.arcondicionado.domain.entity.Pagamento;
import com.example.arcondicionado.dto.request.PagamentoRequest;
import com.example.arcondicionado.dto.response.PagamentoResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class PagamentoMapper {

    public Pagamento toEntity(PagamentoRequest request) {
        Pagamento pagamento = new Pagamento();
        pagamento.setDataPagamento(request.dataPagamento());
        pagamento.setForma(request.forma());
        pagamento.setValor(request.valor());
        return pagamento;
    }

    public PagamentoResponse toDTO(Pagamento pagamento) {
        return new PagamentoResponse(
                pagamento.getValor(), pagamento.getDataPagamento(), pagamento.getForma(),
                pagamento.getStatus()
        );
    }

}
