package com.testingautomation.testingautomationplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.Map;
import java.util.UUID;

public record TestCaseRequestDto(
    @NotBlank @Size(max = 255) String name,
    @NotNull UUID endpointId,
    Map<String, String> requestHeaders,
    Map<String, String> requestQueryParameters,
    Map<String, Object> requestBody,
    Map<String, Object> assertions
) {}
