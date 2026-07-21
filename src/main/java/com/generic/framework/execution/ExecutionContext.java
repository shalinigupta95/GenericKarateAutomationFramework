package com.generic.framework.execution;

import com.generic.framework.enums.ScenarioStatus;

import java.time.Duration;
import java.time.LocalDateTime;

public class ExecutionContext {

    private String scenarioName;
    private String featureName;
    private String executionId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Duration executionDuration;
    private String applicationName;

    private String environment;

    private String browser;

    private String threadName;

    private boolean retry;

    private String screenshotPath;

    private String logFilePath;

    private ScenarioStatus scenarioStatus = ScenarioStatus.NOT_EXECUTED;

    private int retryCount;
    public Duration getExecutionDuration() {
        return executionDuration;
    }

    public void setExecutionDuration(Duration executionDuration) {
        this.executionDuration = executionDuration;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(String featureName) {
        this.featureName = featureName;
    }

    public String getExecutionId() {
        return executionId;
    }

    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public ScenarioStatus getScenarioStatus() {
        return scenarioStatus;
    }

    public void setScenarioStatus(ScenarioStatus scenarioStatus) {
        this.scenarioStatus = scenarioStatus;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }
}