package com.testingautomation.testingautomationplatform.controller;

import com.testingautomation.testingautomationplatform.dto.EndpointRequestDto;
import com.testingautomation.testingautomationplatform.dto.EndpointResponseDto;
import com.testingautomation.testingautomationplatform.service.EndpointManager;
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
@RequestMapping("/api/endpoints")
@RequiredArgsConstructor
@Tag(name = "Endpoint", description = "APIs for managing endpoints")
public class EndpointController {

    private final EndpointManager endpointManager;

    @PostMapping
    @Operation(summary = "Create a new endpoint")
    @ApiResponse(responseCode = "201", description = "Endpoint created successfully")
    public ResponseEntity<EndpointResponseDto> createEndpoint(@Valid @RequestBody EndpointRequestDto requestDto) {
        EndpointResponseDto createdEndpoint = endpointManager.createEndpoint(requestDto);
        return new ResponseEntity<>(createdEndpoint, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all endpoints")
    public ResponseEntity<List<EndpointResponseDto>> getAllEndpoints() {
        List<EndpointResponseDto> endpoints = endpointManager.getAllEndpoints();
        return ResponseEntity.ok(endpoints);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an endpoint by ID")
    @ApiResponse(responseCode = "200", description = "Endpoint found")
    @ApiResponse(responseCode = "404", description = "Endpoint not found")
    public ResponseEntity<EndpointResponseDto> getEndpointById(@PathVariable UUID id) {
        EndpointResponseDto endpoint = endpointManager.getEndpointById(id);
        return ResponseEntity.ok(endpoint);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an endpoint")
    @ApiResponse(responseCode = "200", description = "Endpoint updated successfully")
    @ApiResponse(responseCode = "404", description = "Endpoint not found")
    public ResponseEntity<EndpointResponseDto> updateEndpoint(@PathVariable UUID id, @Valid @RequestBody EndpointRequestDto requestDto) {
        EndpointResponseDto updatedEndpoint = endpointManager.updateEndpoint(id, requestDto);
        return ResponseEntity.ok(updatedEndpoint);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an endpoint")
    @ApiResponse(responseCode = "204", description = "Endpoint deleted successfully")
    @ApiResponse(responseCode = "404", description = "Endpoint not found")
    public ResponseEntity<Void> deleteEndpoint(@PathVariable UUID id) {
        endpointManager.deleteEndpoint(id);
        return ResponseEntity.noContent().build();
    }
}
