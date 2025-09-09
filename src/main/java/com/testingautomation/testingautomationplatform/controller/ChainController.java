package com.testingautomation.testingautomationplatform.controller;

import com.testingautomation.testingautomationplatform.dto.ChainRequestDto;
import com.testingautomation.testingautomationplatform.dto.ChainResponseDto;
import com.testingautomation.testingautomationplatform.service.ChainManager;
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
@RequestMapping("/api/chains")
@RequiredArgsConstructor
@Tag(name = "Chain", description = "APIs for managing chains of test cases")
public class ChainController {

    private final ChainManager chainManager;

    @PostMapping
    @Operation(summary = "Create a new chain")
    @ApiResponse(responseCode = "201", description = "Chain created successfully")
    public ResponseEntity<ChainResponseDto> createChain(@Valid @RequestBody ChainRequestDto requestDto) {
        ChainResponseDto createdChain = chainManager.createChain(requestDto);
        return new ResponseEntity<>(createdChain, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all chains")
    public ResponseEntity<List<ChainResponseDto>> getAllChains() {
        List<ChainResponseDto> chains = chainManager.getAllChains();
        return ResponseEntity.ok(chains);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a chain by ID")
    @ApiResponse(responseCode = "200", description = "Chain found")
    @ApiResponse(responseCode = "404", description = "Chain not found")
    public ResponseEntity<ChainResponseDto> getChainById(@PathVariable UUID id) {
        ChainResponseDto chain = chainManager.getChainById(id);
        return ResponseEntity.ok(chain);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a chain")
    @ApiResponse(responseCode = "200", description = "Chain updated successfully")
    @ApiResponse(responseCode = "404", description = "Chain not found")
    public ResponseEntity<ChainResponseDto> updateChain(@PathVariable UUID id, @Valid @RequestBody ChainRequestDto requestDto) {
        ChainResponseDto updatedChain = chainManager.updateChain(id, requestDto);
        return ResponseEntity.ok(updatedChain);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a chain")
    @ApiResponse(responseCode = "204", description = "Chain deleted successfully")
    @ApiResponse(responseCode = "404", description = "Chain not found")
    public ResponseEntity<Void> deleteChain(@PathVariable UUID id) {
        chainManager.deleteChain(id);
        return ResponseEntity.noContent().build();
    }
}
