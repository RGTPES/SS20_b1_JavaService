package com.example.demo.ss20_b1_javaservice.dto;

public record AuthResponse(
    String accessToken,
    String refreshToken
) {
}
