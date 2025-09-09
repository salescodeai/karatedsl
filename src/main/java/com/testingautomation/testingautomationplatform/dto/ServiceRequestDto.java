package com.testingautomation.testingautomationplatform.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Map;

public record ServiceRequestDto(
    @NotBlank
    @Size(max = 255)
    String name,

    @NotBlank
    @Size(max = 2048)
    String baseUrl,

    Map<String, String> headers,
    Map<String, Object> authentication
) {}
