package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.ServiceRequestDto;
import com.testingautomation.testingautomationplatform.dto.ServiceResponseDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Service;
import com.testingautomation.testingautomationplatform.repository.ServiceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServiceManagerTest {

    @Mock
    private ServiceRepository serviceRepository;

    @Mock
    private DtoMapper dtoMapper;

    @InjectMocks
    private ServiceManager serviceManager;

    private Service service;
    private ServiceRequestDto requestDto;
    private ServiceResponseDto responseDto;
    private UUID serviceId;

    @BeforeEach
    void setUp() {
        serviceId = UUID.randomUUID();

        service = new Service();
        service.setId(serviceId);
        service.setName("Test Service");
        service.setBaseUrl("http://test.com");
        service.setCreatedAt(LocalDateTime.now());
        service.setUpdatedAt(LocalDateTime.now());

        requestDto = new ServiceRequestDto("Test Service", "http://test.com", null, null);
        responseDto = new ServiceResponseDto(serviceId, service.getCreatedAt(), service.getUpdatedAt(), "Test Service", "http://test.com", null, null);
    }

    @Test
    void createService_shouldReturnServiceResponseDto() {
        // Given
        when(dtoMapper.toService(any(ServiceRequestDto.class))).thenReturn(service);
        when(serviceRepository.save(any(Service.class))).thenReturn(service);
        when(dtoMapper.toServiceResponseDto(any(Service.class))).thenReturn(responseDto);

        // When
        ServiceResponseDto result = serviceManager.createService(requestDto);

        // Then
        assertNotNull(result);
        assertEquals(serviceId, result.id());
        assertEquals("Test Service", result.name());
        verify(serviceRepository).save(service);
    }

    @Test
    void getAllServices_shouldReturnListOfServiceResponseDtos() {
        // Given
        when(serviceRepository.findAll()).thenReturn(List.of(service));
        when(dtoMapper.toServiceResponseDto(any(Service.class))).thenReturn(responseDto);

        // When
        List<ServiceResponseDto> results = serviceManager.getAllServices();

        // Then
        assertNotNull(results);
        assertFalse(results.isEmpty());
        assertEquals(1, results.size());
        assertEquals("Test Service", results.get(0).name());
    }

    @Test
    void getServiceById_whenFound_shouldReturnServiceResponseDto() {
        // Given
        when(serviceRepository.findById(serviceId)).thenReturn(Optional.of(service));
        when(dtoMapper.toServiceResponseDto(service)).thenReturn(responseDto);

        // When
        ServiceResponseDto result = serviceManager.getServiceById(serviceId);

        // Then
        assertNotNull(result);
        assertEquals(serviceId, result.id());
    }

    @Test
    void getServiceById_whenNotFound_shouldThrowResourceNotFoundException() {
        // Given
        when(serviceRepository.findById(serviceId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> serviceManager.getServiceById(serviceId));
    }

    @Test
    void updateService_whenFound_shouldReturnUpdatedDto() {
        // Given
        ServiceRequestDto updateDto = new ServiceRequestDto("Updated Service", "http://updated.com", null, null);
        when(serviceRepository.findById(serviceId)).thenReturn(Optional.of(service));
        when(serviceRepository.save(any(Service.class))).thenReturn(service);
        when(dtoMapper.toServiceResponseDto(service)).thenReturn(new ServiceResponseDto(serviceId, null, null, "Updated Service", "http://updated.com", null, null));

        // When
        ServiceResponseDto result = serviceManager.updateService(serviceId, updateDto);

        // Then
        assertNotNull(result);
        assertEquals("Updated Service", result.name());
        verify(dtoMapper).updateServiceFromDto(service, updateDto);
        verify(serviceRepository).save(service);
    }

    @Test
    void deleteService_whenFound_shouldCompleteSuccessfully() {
        // Given
        when(serviceRepository.existsById(serviceId)).thenReturn(true);
        doNothing().when(serviceRepository).deleteById(serviceId);

        // When & Then
        assertDoesNotThrow(() -> serviceManager.deleteService(serviceId));
        verify(serviceRepository).deleteById(serviceId);
    }

    @Test
    void deleteService_whenNotFound_shouldThrowResourceNotFoundException() {
        // Given
        when(serviceRepository.existsById(serviceId)).thenReturn(false);

        // When & Then
        assertThrows(ResourceNotFoundException.class, () -> serviceManager.deleteService(serviceId));
    }
}
