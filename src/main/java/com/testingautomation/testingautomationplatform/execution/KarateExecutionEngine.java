package com.testingautomation.testingautomationplatform.execution;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import com.jayway.jsonpath.JsonPath;
import com.testingautomation.testingautomationplatform.model.Chain;
import com.testingautomation.testingautomationplatform.model.ChainStep;
import com.testingautomation.testingautomationplatform.model.Result;
import com.testingautomation.testingautomationplatform.model.Run;
import com.testingautomation.testingautomationplatform.model.TestCase;
import com.testingautomation.testingautomationplatform.model.enums.ResultStatus;
import com.testingautomation.testingautomationplatform.model.enums.RunStatus;
import com.testingautomation.testingautomationplatform.repository.ResultRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class KarateExecutionEngine {

  private final KarateFeatureGenerator featureGenerator;
  private final ResultRepository resultRepository;
  private final ObjectMapper objectMapper = new ObjectMapper();

  public void execute(Run run) {
    if (run.getTestCase() != null) {
      executeSingleTestCase(run);
    } else if (run.getChain() != null) {
      executeChain(run);
    }
  }

  private void executeSingleTestCase(Run run) {
    TestCase testCase = run.getTestCase();
    Result result = createInitialResult(run, testCase, null);

    try {
      String featureString = featureGenerator.generateFeature(
        testCase,
        run.getEnvironment(),
        null
      );
      Results karateResults = runKarateFeature(featureString, null);
      updateResultFromKarate(result, karateResults);
      run.setStatus(
        karateResults.getFailCount() > 0
          ? RunStatus.FAILED
          : RunStatus.COMPLETED
      );
    } catch (Exception e) {
      log.error(
        "Error during single test case execution for run {}",
        run.getId(),
        e
      );
      result.setStatus(ResultStatus.FAILED);
      result.setResponseLog(e.getMessage());
      run.setStatus(RunStatus.FAILED);
    } finally {
      resultRepository.save(result);
    }
  }

  private void executeChain(Run run) {
    Chain chain = run.getChain();
    Map<String, Object> dataFromPreviousSteps = new HashMap<>();
    boolean chainFailed = false;

    chain
      .getSteps()
      .sort((s1, s2) -> s1.getStepOrder().compareTo(s2.getStepOrder()));

    VariableCapturingHook hook = new VariableCapturingHook();

    for (ChainStep step : chain.getSteps()) {
      if (chainFailed) {
        Result skippedResult = createInitialResult(
          run,
          step.getTestCase(),
          step
        );
        skippedResult.setStatus(ResultStatus.SKIPPED);
        resultRepository.save(skippedResult);
        continue;
      }

      Result result = createInitialResult(run, step.getTestCase(), step);
      try {
        String featureString = featureGenerator.generateFeature(
          step.getTestCase(),
          run.getEnvironment(),
          dataFromPreviousSteps
        );
        Results karateResults = runKarateFeature(featureString, hook);
        updateResultFromKarate(result, karateResults);

        if (karateResults.getFailCount() > 0) {
          chainFailed = true;
          run.setStatus(RunStatus.FAILED);
        } else {
          if (step.getDataMap() != null && !step.getDataMap().isEmpty()) {
            Map<String, Object> vars = hook.getCapturedVariables();
            Object response = vars.get("response");
            if (response != null) {
              try {
                String responseJson = objectMapper.writeValueAsString(response);
                step
                  .getDataMap()
                  .forEach((key, jsonPath) -> {
                    try {
                      Object value = JsonPath.read(responseJson, jsonPath);
                      dataFromPreviousSteps.put(key, value);
                    } catch (Exception e) {
                      log.warn(
                        "Could not read jsonpath '{}' from response for run {}",
                        jsonPath,
                        run.getId(),
                        e
                      );
                    }
                  });
              } catch (JsonProcessingException e) {
                log.error(
                  "Failed to serialize Karate response to JSON for run {}",
                  run.getId(),
                  e
                );
              }
            }
          }
        }
      } catch (Exception e) {
        log.error(
          "Error during chain step execution for run {}",
          run.getId(),
          e
        );
        result.setStatus(ResultStatus.FAILED);
        result.setResponseLog(e.getMessage());
        chainFailed = true;
        run.setStatus(RunStatus.FAILED);
      } finally {
        resultRepository.save(result);
      }
    }
    if (!chainFailed) {
      run.setStatus(RunStatus.COMPLETED);
    }
  }

  private Result createInitialResult(
    Run run,
    TestCase testCase,
    ChainStep chainStep
  ) {
    Result result = new Result();
    result.setRun(run);
    result.setTestCase(testCase);
    result.setChainStep(chainStep);
    result.setStatus(ResultStatus.FAILED); // Default to failed
    return resultRepository.save(result);
  }

  private Results runKarateFeature(String featureString, VariableCapturingHook hook) throws IOException {
    Path featureFile = Files.createTempFile("karate-", ".feature");
    Files.writeString(featureFile, featureString);
    log.info(
      "Executing temporary feature file: {}\n{}",
      featureFile.toAbsolutePath(),
      featureString
    );

    Runner.Builder builder = Runner.path(featureFile.toAbsolutePath().toString()).outputCucumberJson(true);
    if (hook != null) {
        builder.hook(hook);
    }
    Results results = builder.parallel(1);

    return results;
  }

  private void updateResultFromKarate(Result result, Results karateResults) {
    result.setDurationMs(
      karateResults.getEndTime() - karateResults.getStartTime()
    );
    result.setStatus(
      karateResults.getFailCount() > 0
        ? ResultStatus.FAILED
        : ResultStatus.PASSED
    );
    result.setResponseLog(String.join(", ", karateResults.getErrors()));
    result.setRequestLog(karateResults.getReportDir());
  }
}
