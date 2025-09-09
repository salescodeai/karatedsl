package com.testingautomation.testingautomationplatform.dto;

import com.testingautomation.testingautomationplatform.model.enums.RunStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record RunResponseDto(
    UUID id,
    LocalDateTime createdAt,
    RunStatus status,
    LocalDateTime startTime,
    LocalDateTime endTime,
    UUID testCaseId,
    UUID chainId,
    UUID environmentId
) {}
