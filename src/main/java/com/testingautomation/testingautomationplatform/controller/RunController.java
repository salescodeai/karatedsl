package com.testingautomation.testingautomationplatform.controller;

import com.testingautomation.testingautomationplatform.dto.ResultResponseDto;
import com.testingautomation.testingautomationplatform.dto.RunRequestDto;
import com.testingautomation.testingautomationplatform.dto.RunResponseDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.execution.TestExecutionService;
import com.testingautomation.testingautomationplatform.model.Run;
import com.testingautomation.testingautomationplatform.repository.RunRepository;
import com.testingautomation.testingautomationplatform.service.DtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/runs")
@RequiredArgsConstructor
@Tag(name = "Run", description = "APIs for executing tests and viewing results")
public class RunController {

    private final TestExecutionService testExecutionService;
    private final RunRepository runRepository;
    private final DtoMapper dtoMapper;

    @PostMapping
    @Operation(summary = "Start a new test run for a TestCase or a Chain")
    @ApiResponse(responseCode = "202", description = "Run accepted for execution")
    public ResponseEntity<RunResponseDto> startRun(@Valid @RequestBody RunRequestDto runRequestDto) {
        Run run;
        if (runRequestDto.testCaseId() != null) {
            run = testExecutionService.createAndExecuteTestCaseRun(runRequestDto.testCaseId(), runRequestDto.environmentId());
        } else {
            run = testExecutionService.createAndExecuteChainRun(runRequestDto.chainId(), runRequestDto.environmentId());
        }
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(dtoMapper.toRunResponseDto(run));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get the status of a run")
    @ApiResponse(responseCode = "200", description = "Run found")
    @ApiResponse(responseCode = "404", description = "Run not found")
    @Transactional(readOnly = true)
    public ResponseEntity<RunResponseDto> getRunStatus(@PathVariable UUID id) {
        Run run = runRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Run not found with id: " + id));
        return ResponseEntity.ok(dtoMapper.toRunResponseDto(run));
    }

    @GetMapping("/{id}/results")
    @Operation(summary = "Get the detailed results of a run")
    @ApiResponse(responseCode = "200", description = "Results found")
    @ApiResponse(responseCode = "404", description = "Run not found")
    @Transactional(readOnly = true)
    public ResponseEntity<List<ResultResponseDto>> getRunResults(@PathVariable UUID id) {
        Run run = runRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Run not found with id: " + id));

        List<ResultResponseDto> results = run.getResults().stream()
                .map(dtoMapper::toResultResponseDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(results);
    }
}
