package com.testingautomation.testingautomationplatform.dto;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public record TestCaseResponseDto(
    UUID id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String name,
    UUID endpointId,
    Map<String, String> requestHeaders,
    Map<String, String> requestQueryParameters,
    Map<String, Object> requestBody,
    Map<String, Object> assertions
) {}
