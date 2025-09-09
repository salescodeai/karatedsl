package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.EndpointRequestDto;
import com.testingautomation.testingautomationplatform.dto.EndpointResponseDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Endpoint;
import com.testingautomation.testingautomationplatform.model.Service;
import com.testingautomation.testingautomationplatform.repository.EndpointRepository;
import com.testingautomation.testingautomationplatform.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EndpointManager {

    private final EndpointRepository endpointRepository;
    private final ServiceRepository serviceRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public EndpointResponseDto createEndpoint(EndpointRequestDto requestDto) {
        Service service = serviceRepository.findById(requestDto.serviceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + requestDto.serviceId()));
        Endpoint endpoint = dtoMapper.toEndpoint(requestDto, service);
        Endpoint savedEndpoint = endpointRepository.save(endpoint);
        return dtoMapper.toEndpointResponseDto(savedEndpoint);
    }

    @Transactional(readOnly = true)
    public List<EndpointResponseDto> getAllEndpoints() {
        return endpointRepository.findAll().stream()
                .map(dtoMapper::toEndpointResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EndpointResponseDto getEndpointById(UUID id) {
        Endpoint endpoint = endpointRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Endpoint not found with id: " + id));
        return dtoMapper.toEndpointResponseDto(endpoint);
    }

    @Transactional
    public EndpointResponseDto updateEndpoint(UUID id, EndpointRequestDto requestDto) {
        Endpoint endpoint = endpointRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Endpoint not found with id: " + id));
        Service service = serviceRepository.findById(requestDto.serviceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + requestDto.serviceId()));
        dtoMapper.updateEndpointFromDto(endpoint, requestDto, service);
        Endpoint updatedEndpoint = endpointRepository.save(endpoint);
        return dtoMapper.toEndpointResponseDto(updatedEndpoint);
    }

    @Transactional
    public void deleteEndpoint(UUID id) {
        if (!endpointRepository.existsById(id)) {
            throw new ResourceNotFoundException("Endpoint not found with id: " + id);
        }
        endpointRepository.deleteById(id);
    }
}
