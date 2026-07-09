package com.generic.framework.lifecycle;

import java.time.LocalDateTime;

public final class LifecycleContext {

    private final String scenarioName;
    private final String featureName;
    private final String applicationName;
    private final String executionId;
    private final String threadName;
    private final boolean passed;
    private final int retryCount;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    private LifecycleContext(Builder builder) {

        this.scenarioName = builder.scenarioName;
        this.featureName = builder.featureName;
        this.applicationName = builder.applicationName;
        this.executionId = builder.executionId;
        this.threadName = builder.threadName;
        this.passed = builder.passed;
        this.retryCount = builder.retryCount;
        this.startTime = builder.startTime;
        this.endTime = builder.endTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public String getFeatureName() {
        return featureName;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public String getExecutionId() {
        return executionId;
    }

    public String getThreadName() {
        return threadName;
    }

    public boolean isPassed() {
        return passed;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public static final class Builder {

        private String scenarioName;
        private String featureName;
        private String applicationName;
        private String executionId;
        private String threadName;
        private boolean passed;
        private int retryCount;
        private LocalDateTime startTime;
        private LocalDateTime endTime;

        private Builder() {
        }

        public Builder scenarioName(String value) {
            this.scenarioName = value;
            return this;
        }

        public Builder featureName(String value) {
            this.featureName = value;
            return this;
        }

        public Builder applicationName(String value) {
            this.applicationName = value;
            return this;
        }

        public Builder executionId(String value) {
            this.executionId = value;
            return this;
        }

        public Builder threadName(String value) {
            this.threadName = value;
            return this;
        }

        public Builder passed(boolean value) {
            this.passed = value;
            return this;
        }

        public Builder retryCount(int value) {
            this.retryCount = value;
            return this;
        }

        public Builder startTime(LocalDateTime value) {
            this.startTime = value;
            return this;
        }

        public Builder endTime(LocalDateTime value) {
            this.endTime = value;
            return this;
        }

        public LifecycleContext build() {
            return new LifecycleContext(this);
        }
    }
}