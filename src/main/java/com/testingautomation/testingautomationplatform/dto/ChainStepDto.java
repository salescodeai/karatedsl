package com.testingautomation.testingautomationplatform.dto;

import jakarta.validation.constraints.NotNull;
import java.util.Map;
import java.util.UUID;

public record ChainStepDto(
    @NotNull UUID testCaseId,
    @NotNull Integer stepOrder,
    Map<String, String> dataMap
) {}
