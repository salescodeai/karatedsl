package com.testingautomation.testingautomationplatform.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public record ChainRequestDto(
    @NotBlank @Size(max = 255) String name,
    @Size(max = 1024) String description,
    @Valid List<ChainStepDto> steps
) {}
