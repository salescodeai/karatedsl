package com.testingautomation.testingautomationplatform.execution;

import com.testingautomation.testingautomationplatform.exception.ResourceNotFoundException;
import com.testingautomation.testingautomationplatform.model.Chain;
import com.testingautomation.testingautomationplatform.model.Environment;
import com.testingautomation.testingautomationplatform.model.Run;
import com.testingautomation.testingautomationplatform.model.TestCase;
import com.testingautomation.testingautomationplatform.model.enums.RunStatus;
import com.testingautomation.testingautomationplatform.repository.ChainRepository;
import com.testingautomation.testingautomationplatform.repository.EnvironmentRepository;
import com.testingautomation.testingautomationplatform.repository.RunRepository;
import com.testingautomation.testingautomationplatform.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestExecutionService {

    private final RunRepository runRepository;
    private final TestCaseRepository testCaseRepository;
    private final ChainRepository chainRepository;
    private final EnvironmentRepository environmentRepository;
    private final KarateExecutionEngine karateExecutionEngine;

    @Transactional
    public Run createAndExecuteTestCaseRun(UUID testCaseId, UUID environmentId) {
        TestCase testCase = testCaseRepository.findById(testCaseId)
                .orElseThrow(() -> new ResourceNotFoundException("TestCase not found: " + testCaseId));
        Environment environment = findEnvironment(environmentId);

        Run run = new Run();
        run.setTestCase(testCase);
        run.setEnvironment(environment);
        run.setStatus(RunStatus.PENDING);
        Run savedRun = runRepository.save(run);

        startAsyncExecution(savedRun.getId());
        return savedRun;
    }

    @Transactional
    public Run createAndExecuteChainRun(UUID chainId, UUID environmentId) {
        Chain chain = chainRepository.findById(chainId)
                .orElseThrow(() -> new ResourceNotFoundException("Chain not found: " + chainId));
        Environment environment = findEnvironment(environmentId);

        Run run = new Run();
        run.setChain(chain);
        run.setEnvironment(environment);
        run.setStatus(RunStatus.PENDING);
        Run savedRun = runRepository.save(run);

        startAsyncExecution(savedRun.getId());
        return savedRun;
    }

    @Async("taskExecutor")
    @Transactional
    public void startAsyncExecution(UUID runId) {
        // Re-fetch the entity in the new transaction
        Run run = runRepository.findById(runId)
                .orElseThrow(() -> new ResourceNotFoundException("Run not found: " + runId));

        log.info("Starting async execution for Run ID: {}", run.getId());

        run.setStartTime(LocalDateTime.now());
        run.setStatus(RunStatus.RUNNING);
        runRepository.save(run);

        try {
            karateExecutionEngine.execute(run);
        } catch (Exception e) {
            log.error("Execution failed for Run ID: {}", run.getId(), e);
            run.setStatus(RunStatus.FAILED);
        } finally {
            run.setEndTime(LocalDateTime.now());
            // The status is set to COMPLETED or FAILED inside the engine
            runRepository.save(run);
            log.info("Finished execution for Run ID: {}", run.getId());
        }
    }

    private Environment findEnvironment(UUID environmentId) {
        return (environmentId != null) ? environmentRepository.findById(environmentId).orElse(null) : null;
    }
}
