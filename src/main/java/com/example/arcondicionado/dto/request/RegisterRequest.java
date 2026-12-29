package com.example.arcondicionado.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank String nome,
        @NotBlank String telefone,
        @NotBlank String cpf,
        @NotBlank @Email String email,
        @NotBlank String password
) {
}
