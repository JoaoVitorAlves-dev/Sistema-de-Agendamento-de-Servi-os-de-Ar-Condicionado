package com.example.arcondicionado.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EquipamentoRequest(
        @NotBlank String marca,
        @NotBlank String modelo,
        @NotNull @Positive Integer btus,
        @NotBlank String tipo
) {
}
