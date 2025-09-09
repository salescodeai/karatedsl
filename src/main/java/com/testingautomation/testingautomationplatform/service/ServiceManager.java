package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.ServiceRequestDto;
import com.testingautomation.testingautomationplatform.dto.ServiceResponseDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Service;
import com.testingautomation.testingautomationplatform.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ServiceManager {

    private final ServiceRepository serviceRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public ServiceResponseDto createService(ServiceRequestDto requestDto) {
        Service service = dtoMapper.toService(requestDto);
        Service savedService = serviceRepository.save(service);
        return dtoMapper.toServiceResponseDto(savedService);
    }

    @Transactional(readOnly = true)
    public List<ServiceResponseDto> getAllServices() {
        return serviceRepository.findAll().stream()
                .map(dtoMapper::toServiceResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ServiceResponseDto getServiceById(UUID id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        return dtoMapper.toServiceResponseDto(service);
    }

    @Transactional
    public ServiceResponseDto updateService(UUID id, ServiceRequestDto requestDto) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        dtoMapper.updateServiceFromDto(service, requestDto);
        Service updatedService = serviceRepository.save(service);
        return dtoMapper.toServiceResponseDto(updatedService);
    }

    @Transactional
    public void deleteService(UUID id) {
        if (!serviceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Service not found with id: " + id);
        }
        serviceRepository.deleteById(id);
    }
}
