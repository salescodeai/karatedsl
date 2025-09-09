package com.testingautomation.testingautomationplatform.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import java.util.UUID;

public record RunRequestDto(
    UUID testCaseId,
    UUID chainId,
    UUID environmentId
) {
    @AssertTrue(message = "Either testCaseId or chainId must be provided, but not both")
    @JsonIgnore
    private boolean isExactlyOneNotNull() {
        return (testCaseId != null && chainId == null) || (testCaseId == null && chainId != null);
    }
}
