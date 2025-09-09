package com.testingautomation.testingautomationplatform.dto;

import com.testingautomation.testingautomationplatform.model.enums.ResultStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record ResultResponseDto(
    UUID id,
    LocalDateTime createdAt,
    ResultStatus status,
    long durationMs,
    String requestLog,
    String responseLog,
    UUID testCaseId,
    Integer stepOrder
) {}
