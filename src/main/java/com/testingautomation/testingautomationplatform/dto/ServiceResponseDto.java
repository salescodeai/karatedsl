package com.testingautomation.testingautomationplatform.dto;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record ServiceResponseDto(
    UUID id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String name,
    String baseUrl,
    Map<String, String> headers,
    Map<String, Object> authentication
) {}
