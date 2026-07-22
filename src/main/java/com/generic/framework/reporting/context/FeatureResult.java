package com.generic.framework.reporting.context;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents one Karate feature execution.
 */
public class FeatureResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private String featureName;

    private String featurePath;

    private int totalScenarios;

    private int passedScenarios;

    private int failedScenarios;

    private int skippedScenarios;

    private List<ScenarioResult> scenarios =
            new ArrayList<>();

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }

    public String getFeaturePath() {
        return featurePath;
    }

    public void setFeaturePath(String featurePath) {
        this.featurePath = featurePath;
    }

    public int getTotalScenarios() {
        return totalScenarios;
    }

    public void setTotalScenarios(int totalScenarios) {
        this.totalScenarios = totalScenarios;
    }

    public int getPassedScenarios() {
        return passedScenarios;
    }

    public void setPassedScenarios(int passedScenarios) {
        this.passedScenarios = passedScenarios;
    }

    public int getFailedScenarios() {
        return failedScenarios;
    }

    public void setFailedScenarios(int failedScenarios) {
        this.failedScenarios = failedScenarios;
    }

    public int getSkippedScenarios() {
        return skippedScenarios;
    }

    public void setSkippedScenarios(int skippedScenarios) {
        this.skippedScenarios = skippedScenarios;
    }

    public List<ScenarioResult> getScenarios() {
        return scenarios;
    }

    public void setScenarios(
            List<ScenarioResult> scenarios) {

        this.scenarios = scenarios;
    }

    public void addScenario(
            ScenarioResult scenario) {

        scenarios.add(scenario);

        totalScenarios++;

        switch (scenario.getStatus()) {

            case PASSED -> passedScenarios++;

            case FAILED -> failedScenarios++;

            case SKIPPED -> skippedScenarios++;
        }
    }
}