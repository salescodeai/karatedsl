package com.testingautomation.testingautomationplatform.dto;

public record JwtAuthenticationResponseDto(
    String accessToken,
    String tokenType
) {
    public JwtAuthenticationResponseDto(String accessToken) {
        this(accessToken, "Bearer");
    }
}
