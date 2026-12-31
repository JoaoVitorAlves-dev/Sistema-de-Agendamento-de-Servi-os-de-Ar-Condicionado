package com.example.arcondicionado.dto.response;

import com.example.arcondicionado.domain.enums.Role;

public record TecnicoResponse(
        String nome,
        String telefone,
        String email,
        Role role,
        Boolean ativo
) {
}
