package com.testingautomation.testingautomationplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Map;
import java.util.UUID;

public record EndpointRequestDto(
    @NotBlank @Size(max = 255) String name,
    @NotBlank @Size(max = 10) String method,
    @NotBlank @Size(max = 2048) String path,
    @NotNull UUID serviceId,
    Map<String, String> defaultHeaders,
    Map<String, String> defaultQueryParameters,
    Map<String, Object> defaultBodySchema
) {}
