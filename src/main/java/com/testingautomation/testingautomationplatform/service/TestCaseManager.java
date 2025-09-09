package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.TestCaseRequestDto;
import com.testingautomation.testingautomationplatform.dto.TestCaseResponseDto;
import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Endpoint;
import com.testingautomation.testingautomationplatform.model.TestCase;
import com.testingautomation.testingautomationplatform.repository.EndpointRepository;
import com.testingautomation.testingautomationplatform.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TestCaseManager {

    private final TestCaseRepository testCaseRepository;
    private final EndpointRepository endpointRepository;
    private final DtoMapper dtoMapper;

    @Transactional
    public TestCaseResponseDto createTestCase(TestCaseRequestDto requestDto) {
        Endpoint endpoint = endpointRepository.findById(requestDto.endpointId())
                .orElseThrow(() -> new ResourceNotFoundException("Endpoint not found with id: " + requestDto.endpointId()));
        TestCase testCase = dtoMapper.toTestCase(requestDto, endpoint);
        TestCase savedTestCase = testCaseRepository.save(testCase);
        return dtoMapper.toTestCaseResponseDto(savedTestCase);
    }

    @Transactional(readOnly = true)
    public List<TestCaseResponseDto> getAllTestCases() {
        return testCaseRepository.findAll().stream()
                .map(dtoMapper::toTestCaseResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TestCaseResponseDto getTestCaseById(UUID id) {
        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TestCase not found with id: " + id));
        return dtoMapper.toTestCaseResponseDto(testCase);
    }

    @Transactional
    public TestCaseResponseDto updateTestCase(UUID id, TestCaseRequestDto requestDto) {
        TestCase testCase = testCaseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TestCase not found with id: " + id));
        Endpoint endpoint = endpointRepository.findById(requestDto.endpointId())
                .orElseThrow(() -> new ResourceNotFoundException("Endpoint not found with id: " + requestDto.endpointId()));
        dtoMapper.updateTestCaseFromDto(testCase, requestDto, endpoint);
        TestCase updatedTestCase = testCaseRepository.save(testCase);
        return dtoMapper.toTestCaseResponseDto(updatedTestCase);
    }

    @Transactional
    public void deleteTestCase(UUID id) {
        if (!testCaseRepository.existsById(id)) {
            throw new ResourceNotFoundException("TestCase not found with id: " + id);
        }
        testCaseRepository.deleteById(id);
    }
}
