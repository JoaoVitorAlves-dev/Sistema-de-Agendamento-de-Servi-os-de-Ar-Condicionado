package com.example.arcondicionado.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TecnicoRequest(
        @NotBlank String nome,
        @NotBlank String telefone,
        @NotBlank String email,
        @NotBlank String password
) {
}
