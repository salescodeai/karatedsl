package com.testingautomation.testingautomationplatform.dto;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record EndpointResponseDto(
    UUID id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String name,
    String method,
    String path,
    UUID serviceId,
    Map<String, String> defaultHeaders,
    Map<String, String> defaultQueryParameters,
    Map<String, Object> defaultBodySchema
) {}
