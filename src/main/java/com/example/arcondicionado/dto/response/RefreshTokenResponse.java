package com.example.arcondicionado.dto.response;

public record RefreshTokenResponse(
        String accessToken,
        String refreshToken
) {
}
