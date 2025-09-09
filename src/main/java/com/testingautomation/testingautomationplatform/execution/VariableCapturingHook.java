package com.testingautomation.testingautomationplatform.execution;

import com.intuit.karate.RuntimeHook;
import com.intuit.karate.core.FeatureRuntime;
import com.intuit.karate.core.ScenarioRuntime;
import com.intuit.karate.core.Step;
import com.intuit.karate.core.StepResult;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VariableCapturingHook implements RuntimeHook {

  private static final Logger logger = LoggerFactory.getLogger(
    VariableCapturingHook.class
  );
  private final Map<String, Object> capturedVariables = new HashMap<>();

  @Override
  public boolean beforeScenario(ScenarioRuntime sr) {
    return true;
  }

  @Override
  public void afterScenario(ScenarioRuntime sr) {
    try {
      if (sr.result.isFailed()) {
        logger.error("Scenario failed: {}", sr.result.getError().getMessage());
        return;
      }
      // This is the most reliable way to get all variables after a scenario has run
      if (sr.engine != null) {
          capturedVariables.putAll(sr.engine.getAllVariablesAsMap());
      }
    } catch (Exception e) {
      logger.warn(
        "Could not capture variables from scenario: {}",
        sr.scenario.getName(),
        e
      );
    }
  }

  @Override
  public boolean beforeFeature(FeatureRuntime fr) {
    return true;
  }

  @Override
  public void afterFeature(FeatureRuntime fr) {
    // This method is part of the interface
  }

  @Override
  public boolean beforeStep(Step step, ScenarioRuntime sr) {
    // This method must return a boolean
    return true;
  }

  @Override
  public void afterStep(StepResult result, ScenarioRuntime sr) {
    // This method is part of the interface
  }

  public Map<String, Object> getCapturedVariables() {
    return new HashMap<>(capturedVariables);
  }
}
