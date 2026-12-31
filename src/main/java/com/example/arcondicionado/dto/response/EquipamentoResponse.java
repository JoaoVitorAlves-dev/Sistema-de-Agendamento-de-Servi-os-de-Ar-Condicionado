package com.example.arcondicionado.dto.response;

public record EquipamentoResponse(
        String marca,
        String modelo,
        Integer btus,
        String tipo
) {
}
