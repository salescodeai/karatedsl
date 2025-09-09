package com.testingautomation.testingautomationplatform.execution;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testingautomation.testingautomationplatform.model.Endpoint;
import com.testingautomation.testingautomationplatform.model.Environment;
import com.testingautomation.testingautomationplatform.model.Service;
import com.testingautomation.testingautomationplatform.model.TestCase;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class KarateFeatureGenerator {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String generateFeature(TestCase testCase, Environment environment, Map<String, Object> dataFromPreviousSteps) {
        Endpoint endpoint = testCase.getEndpoint();
        Service service = endpoint.getService();

        StringBuilder feature = new StringBuilder();
        feature.append("Feature: ").append(testCase.getName()).append("\n\n");

        // Background
        feature.append("Background:\n");
        feature.append("  * url '").append(service.getBaseUrl()).append("'\n");

        // Inject variables from previous steps
        if (dataFromPreviousSteps != null) {
            dataFromPreviousSteps.forEach((key, value) -> {
                feature.append("  * def ").append(key).append(" = ").append(toJson(value)).append("\n");
            });
        }

        // Environment variables
        if (environment != null && environment.getVariables() != null) {
            environment.getVariables().forEach((key, value) -> {
                feature.append("  * def ").append(key).append(" = ").append(toJson(value)).append("\n");
            });
        }

        // Merge headers
        Map<String, String> headers = new HashMap<>();
        if (service.getHeaders() != null) headers.putAll(service.getHeaders());
        if (endpoint.getDefaultHeaders() != null) headers.putAll(endpoint.getDefaultHeaders());
        if (testCase.getRequestHeaders() != null) headers.putAll(testCase.getRequestHeaders());
        if (!headers.isEmpty()) {
            feature.append("  * headers ").append(toJson(headers)).append("\n");
        }

        // Merge query params
        Map<String, String> params = new HashMap<>();
        if (endpoint.getDefaultQueryParameters() != null) params.putAll(endpoint.getDefaultQueryParameters());
        if (testCase.getRequestQueryParameters() != null) params.putAll(testCase.getRequestQueryParameters());
        if (!params.isEmpty()) {
            feature.append("  * params ").append(toJson(params)).append("\n");
        }

        // Scenario
        feature.append("\nScenario: Execute test case\n");
        feature.append("  * path '").append(endpoint.getPath()).append("'\n");

        if (testCase.getRequestBody() != null && !testCase.getRequestBody().isEmpty()) {
            feature.append("  * request ").append(toJson(testCase.getRequestBody())).append("\n");
        }

        feature.append("  * method ").append(endpoint.getMethod()).append("\n");

        // Assertions
        if (testCase.getAssertions() != null) {
            testCase.getAssertions().forEach((key, value) -> {
                if (key.equalsIgnoreCase("status")) {
                    feature.append("  * status ").append(value).append("\n");
                } else {
                    feature.append("  * match ").append(key).append(" == ").append(toJson(value)).append("\n");
                }
            });
        }

        return feature.toString();
    }

    private String toJson(Object obj) {
        try {
            // Pretty print for readability in logs/temp files
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            // Fallback to a simple string representation
            return "\"" + obj.toString().replace("\"", "\\\"") + "\"";
        }
    }
}
