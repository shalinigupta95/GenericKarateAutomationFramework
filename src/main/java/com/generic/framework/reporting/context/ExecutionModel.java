package com.generic.framework.reporting.context;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Complete execution model.
 */
public class ExecutionModel
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private String executionId;

    private String environment;

    private String browser;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Duration executionDuration;

    private ExecutionStatistics statistics =
            new ExecutionStatistics();

    private List<FeatureResult> features =
            new ArrayList<>();

    public String getExecutionId() {
        return executionId;
    }

    public void setExecutionId(
            String executionId) {

        this.executionId = executionId;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(
            String environment) {

        this.environment = environment;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(
            String browser) {

        this.browser = browser;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(
            LocalDateTime startTime) {

        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(
            LocalDateTime endTime) {

        this.endTime = endTime;
    }

    public Duration getExecutionDuration() {
        return executionDuration;
    }

    public void setExecutionDuration(
            Duration executionDuration) {

        this.executionDuration =
                executionDuration;
    }

    public ExecutionStatistics getStatistics() {
        return statistics;
    }

    public void setStatistics(
            ExecutionStatistics statistics) {

        this.statistics = statistics;
    }

    public List<FeatureResult> getFeatures() {
        return features;
    }

    public void setFeatures(
            List<FeatureResult> features) {

        this.features = features;
    }

    public void completeExecution() {

        endTime = LocalDateTime.now();

        if (startTime != null) {

            executionDuration =
                    Duration.between(
                            startTime,
                            endTime);
        }
    }
}