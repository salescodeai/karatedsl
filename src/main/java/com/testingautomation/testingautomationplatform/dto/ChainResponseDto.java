package com.testingautomation.testingautomationplatform.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ChainResponseDto(
    UUID id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String name,
    String description,
    List<ChainStepDto> steps
) {}
