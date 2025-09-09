package com.testingautomation.testingautomationplatform.controller;

import com.testingautomation.testingautomationplatform.dto.ServiceRequestDto;
import com.testingautomation.testingautomationplatform.dto.ServiceResponseDto;
import com.testingautomation.testingautomationplatform.service.ServiceManager;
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
@RequestMapping("/api/services")
@RequiredArgsConstructor
@Tag(name = "Service", description = "APIs for managing services")
public class ServiceController {

    private final ServiceManager serviceManager;

    @PostMapping
    @Operation(summary = "Create a new service")
    @ApiResponse(responseCode = "201", description = "Service created successfully")
    public ResponseEntity<ServiceResponseDto> createService(@Valid @RequestBody ServiceRequestDto requestDto) {
        ServiceResponseDto createdService = serviceManager.createService(requestDto);
        return new ResponseEntity<>(createdService, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all services")
    public ResponseEntity<List<ServiceResponseDto>> getAllServices() {
        List<ServiceResponseDto> services = serviceManager.getAllServices();
        return ResponseEntity.ok(services);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a service by ID")
    @ApiResponse(responseCode = "200", description = "Service found")
    @ApiResponse(responseCode = "404", description = "Service not found")
    public ResponseEntity<ServiceResponseDto> getServiceById(@PathVariable UUID id) {
        ServiceResponseDto service = serviceManager.getServiceById(id);
        return ResponseEntity.ok(service);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a service")
    @ApiResponse(responseCode = "200", description = "Service updated successfully")
    @ApiResponse(responseCode = "404", description = "Service not found")
    public ResponseEntity<ServiceResponseDto> updateService(@PathVariable UUID id, @Valid @RequestBody ServiceRequestDto requestDto) {
        ServiceResponseDto updatedService = serviceManager.updateService(id, requestDto);
        return ResponseEntity.ok(updatedService);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a service")
    @ApiResponse(responseCode = "204", description = "Service deleted successfully")
    @ApiResponse(responseCode = "404", description = "Service not found")
    public ResponseEntity<Void> deleteService(@PathVariable UUID id) {
        serviceManager.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
