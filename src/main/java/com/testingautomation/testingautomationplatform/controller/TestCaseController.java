package com.testingautomation.testingautomationplatform.controller;

import com.testingautomation.testingautomationplatform.dto.TestCaseRequestDto;
import com.testingautomation.testingautomationplatform.dto.TestCaseResponseDto;
import com.testingautomation.testingautomationplatform.service.TestCaseManager;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/testcases")
@RequiredArgsConstructor
@Tag(name = "Test Case", description = "APIs for managing test cases")
public class TestCaseController {

    private final TestCaseManager testCaseManager;

    @PostMapping
    @Operation(summary = "Create a new test case")
    @ApiResponse(responseCode = "201", description = "Test case created successfully")
    public ResponseEntity<TestCaseResponseDto> createTestCase(@Valid @RequestBody TestCaseRequestDto requestDto) {
        TestCaseResponseDto createdTestCase = testCaseManager.createTestCase(requestDto);
        return new ResponseEntity<>(createdTestCase, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all test cases")
    public ResponseEntity<List<TestCaseResponseDto>> getAllTestCases() {
        List<TestCaseResponseDto> testCases = testCaseManager.getAllTestCases();
        return ResponseEntity.ok(testCases);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a test case by ID")
    @ApiResponse(responseCode = "200", description = "Test case found")
    @ApiResponse(responseCode = "404", description = "Test case not found")
    public ResponseEntity<TestCaseResponseDto> getTestCaseById(@PathVariable UUID id) {
        TestCaseResponseDto testCase = testCaseManager.getTestCaseById(id);
        return ResponseEntity.ok(testCase);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a test case")
    @ApiResponse(responseCode = "200", description = "Test case updated successfully")
    @ApiResponse(responseCode = "404", description = "Test case not found")
    public ResponseEntity<TestCaseResponseDto> updateTestCase(@PathVariable UUID id, @Valid @RequestBody TestCaseRequestDto requestDto) {
        TestCaseResponseDto updatedTestCase = testCaseManager.updateTestCase(id, requestDto);
        return ResponseEntity.ok(updatedTestCase);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a test case")
    @ApiResponse(responseCode = "204", description = "Test case deleted successfully")
    @ApiResponse(responseCode = "404", description = "Test case not found")
    public ResponseEntity<Void> deleteTestCase(@PathVariable UUID id) {
        testCaseManager.deleteTestCase(id);
        return ResponseEntity.noContent().build();
    }
}
