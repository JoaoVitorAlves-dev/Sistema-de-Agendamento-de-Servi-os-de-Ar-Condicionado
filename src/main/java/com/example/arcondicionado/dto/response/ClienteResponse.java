package com.example.arcondicionado.dto.response;

import com.example.arcondicionado.domain.enums.Role;

public record ClienteResponse(
        String nome,
        String telefone,
        String cpf,
        String email,
        Role role
) {
}
