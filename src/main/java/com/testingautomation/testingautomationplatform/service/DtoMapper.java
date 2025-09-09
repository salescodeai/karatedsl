package com.testingautomation.testingautomationplatform.service;

import com.testingautomation.testingautomationplatform.dto.*;
import com.testingautomation.testingautomationplatform.model.*;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class DtoMapper {

    // Service Mappers
    public Service toService(ServiceRequestDto dto) {
        Service service = new Service();
        service.setName(dto.name());
        service.setBaseUrl(dto.baseUrl());
        service.setHeaders(dto.headers());
        service.setAuthentication(dto.authentication());
        return service;
    }

    public void updateServiceFromDto(Service service, ServiceRequestDto dto) {
        service.setName(dto.name());
        service.setBaseUrl(dto.baseUrl());
        service.setHeaders(dto.headers());
        service.setAuthentication(dto.authentication());
    }

    public ServiceResponseDto toServiceResponseDto(Service service) {
        return new ServiceResponseDto(
                service.getId(),
                service.getCreatedAt(),
                service.getUpdatedAt(),
                service.getName(),
                service.getBaseUrl(),
                service.getHeaders(),
                service.getAuthentication()
        );
    }

    // Endpoint Mappers
    public Endpoint toEndpoint(EndpointRequestDto dto, Service service) {
        Endpoint endpoint = new Endpoint();
        endpoint.setName(dto.name());
        endpoint.setMethod(dto.method());
        endpoint.setPath(dto.path());
        endpoint.setService(service);
        endpoint.setDefaultHeaders(dto.defaultHeaders());
        endpoint.setDefaultQueryParameters(dto.defaultQueryParameters());
        endpoint.setDefaultBodySchema(dto.defaultBodySchema());
        return endpoint;
    }

    public void updateEndpointFromDto(Endpoint endpoint, EndpointRequestDto dto, Service service) {
        endpoint.setName(dto.name());
        endpoint.setMethod(dto.method());
        endpoint.setPath(dto.path());
        endpoint.setService(service);
        endpoint.setDefaultHeaders(dto.defaultHeaders());
        endpoint.setDefaultQueryParameters(dto.defaultQueryParameters());
        endpoint.setDefaultBodySchema(dto.defaultBodySchema());
    }

    public EndpointResponseDto toEndpointResponseDto(Endpoint endpoint) {
        return new EndpointResponseDto(
                endpoint.getId(),
                endpoint.getCreatedAt(),
                endpoint.getUpdatedAt(),
                endpoint.getName(),
                endpoint.getMethod(),
                endpoint.getPath(),
                endpoint.getService().getId(),
                endpoint.getDefaultHeaders(),
                endpoint.getDefaultQueryParameters(),
                endpoint.getDefaultBodySchema()
        );
    }

    // TestCase Mappers
    public TestCase toTestCase(TestCaseRequestDto dto, Endpoint endpoint) {
        TestCase testCase = new TestCase();
        testCase.setName(dto.name());
        testCase.setEndpoint(endpoint);
        testCase.setRequestHeaders(dto.requestHeaders());
        testCase.setRequestQueryParameters(dto.requestQueryParameters());
        testCase.setRequestBody(dto.requestBody());
        testCase.setAssertions(dto.assertions());
        return testCase;
    }

    public void updateTestCaseFromDto(TestCase testCase, TestCaseRequestDto dto, Endpoint endpoint) {
        testCase.setName(dto.name());
        testCase.setEndpoint(endpoint);
        testCase.setRequestHeaders(dto.requestHeaders());
        testCase.setRequestQueryParameters(dto.requestQueryParameters());
        testCase.setRequestBody(dto.requestBody());
        testCase.setAssertions(dto.assertions());
    }

    public TestCaseResponseDto toTestCaseResponseDto(TestCase testCase) {
        return new TestCaseResponseDto(
                testCase.getId(),
                testCase.getCreatedAt(),
                testCase.getUpdatedAt(),
                testCase.getName(),
                testCase.getEndpoint().getId(),
                testCase.getRequestHeaders(),
                testCase.getRequestQueryParameters(),
                testCase.getRequestBody(),
                testCase.getAssertions()
        );
    }

    // Chain and ChainStep Mappers
    public Chain toChain(ChainRequestDto dto) {
        Chain chain = new Chain();
        chain.setName(dto.name());
        chain.setDescription(dto.description());
        return chain;
    }

    public ChainStep toChainStep(ChainStepDto dto, Chain chain, TestCase testCase) {
        ChainStep chainStep = new ChainStep();
        chainStep.setChain(chain);
        chainStep.setTestCase(testCase);
        chainStep.setStepOrder(dto.stepOrder());
        chainStep.setDataMap(dto.dataMap());
        return chainStep;
    }

    public ChainResponseDto toChainResponseDto(Chain chain) {
        return new ChainResponseDto(
                chain.getId(),
                chain.getCreatedAt(),
                chain.getUpdatedAt(),
                chain.getName(),
                chain.getDescription(),
                chain.getSteps().stream()
                        .map(this::toChainStepDto)
                        .collect(Collectors.toList())
        );
    }

    public ChainStepDto toChainStepDto(ChainStep chainStep) {
        return new ChainStepDto(
                chainStep.getTestCase().getId(),
                chainStep.getStepOrder(),
                chainStep.getDataMap()
        );
    }

    // Run and Result Mappers
    public RunResponseDto toRunResponseDto(Run run) {
        return new RunResponseDto(
                run.getId(),
                run.getCreatedAt(),
                run.getStatus(),
                run.getStartTime(),
                run.getEndTime(),
                run.getTestCase() != null ? run.getTestCase().getId() : null,
                run.getChain() != null ? run.getChain().getId() : null,
                run.getEnvironment() != null ? run.getEnvironment().getId() : null
        );
    }

    public ResultResponseDto toResultResponseDto(Result result) {
        return new ResultResponseDto(
                result.getId(),
                result.getCreatedAt(),
                result.getStatus(),
                result.getDurationMs(),
                result.getRequestLog(),
                result.getResponseLog(),
                result.getTestCase().getId(),
                result.getChainStep() != null ? result.getChainStep().getStepOrder() : null
        );
    }
}
