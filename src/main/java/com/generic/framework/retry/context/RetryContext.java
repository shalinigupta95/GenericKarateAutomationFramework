package com.generic.framework.retry.context;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Maintains retry execution information for a single scenario.
 * Thread-safe implementation for parallel execution.
 */
public final class RetryContext implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Feature name.
     */
    private String featureName;

    /**
     * Scenario name.
     */
    private String scenarioName;

    /**
     * Scenario id.
     */
    private String scenarioId;

    /**
     * Retry attempt.
     */
    private final AtomicInteger currentRetryCount =
            new AtomicInteger(0);

    /**
     * Maximum retry allowed.
     */
    private int maxRetryCount;

    /**
     * Retry started.
     */
    private LocalDateTime retryStartTime;

    /**
     * Retry completed.
     */
    private LocalDateTime retryEndTime;

    /**
     * Retry duration.
     */
    private Duration retryDuration =
            Duration.ZERO;

    /**
     * Retry successful.
     */
    private final AtomicBoolean retrySuccessful =
            new AtomicBoolean(false);

    /**
     * Retry executed.
     */
    private final AtomicBoolean retryExecuted =
            new AtomicBoolean(false);

    /**
     * Retry skipped.
     */
    private final AtomicBoolean retrySkipped =
            new AtomicBoolean(false);

    /**
     * Failure reason.
     */
    private String failureReason;

    /**
     * Failure exception.
     */
    private Throwable exception;

    public RetryContext() {
    }

    /**
     * Marks retry execution start.
     */
    public void startRetry() {

        retryExecuted.set(true);

        retryStartTime =
                LocalDateTime.now();
    }

    /**
     * Marks retry completion.
     */
    public void finishRetry() {

        retryEndTime =
                LocalDateTime.now();

        if (retryStartTime != null) {

            retryDuration =
                    Duration.between(
                            retryStartTime,
                            retryEndTime);
        }
    }

    /**
     * Increment retry count.
     *
     * @return updated retry count
     */
    public int incrementRetryCount() {

        return currentRetryCount.incrementAndGet();
    }

    /**
     * Returns true if another retry is allowed.
     */
    public boolean canRetry() {

        return currentRetryCount.get()
                < maxRetryCount;
    }

    /**
     * Reset retry information.
     */
    public void reset() {

        currentRetryCount.set(0);

        retryExecuted.set(false);

        retrySuccessful.set(false);

        retrySkipped.set(false);

        retryDuration =
                Duration.ZERO;

        retryStartTime = null;

        retryEndTime = null;

        failureReason = null;

        exception = null;
    }

    public String getFeatureName() {
        return featureName;
    }

    public void setFeatureName(
            String featureName) {
        this.featureName = featureName;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(
            String scenarioName) {
        this.scenarioName = scenarioName;
    }

    public String getScenarioId() {
        return scenarioId;
    }

    public void setScenarioId(
            String scenarioId) {
        this.scenarioId = scenarioId;
    }

    public int getCurrentRetryCount() {
        return currentRetryCount.get();
    }

    public void setCurrentRetryCount(
            int retryCount) {
        currentRetryCount.set(retryCount);
    }

    public int getMaxRetryCount() {
        return maxRetryCount;
    }

    public void setMaxRetryCount(
            int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }

    public LocalDateTime getRetryStartTime() {
        return retryStartTime;
    }

    public LocalDateTime getRetryEndTime() {
        return retryEndTime;
    }

    public Duration getRetryDuration() {
        return retryDuration;
    }

    public boolean isRetrySuccessful() {
        return retrySuccessful.get();
    }

    public void setRetrySuccessful(
            boolean retrySuccessful) {

        this.retrySuccessful.set(
                retrySuccessful);
    }

    public boolean isRetryExecuted() {
        return retryExecuted.get();
    }

    public void setRetryExecuted(
            boolean retryExecuted) {

        this.retryExecuted.set(
                retryExecuted);
    }

    public boolean isRetrySkipped() {
        return retrySkipped.get();
    }

    public void setRetrySkipped(
            boolean retrySkipped) {

        this.retrySkipped.set(
                retrySkipped);
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(
            String failureReason) {
        this.failureReason = failureReason;
    }

    public Throwable getException() {
        return exception;
    }

    public void setException(
            Throwable exception) {
        this.exception = exception;
    }

    @Override
    public String toString() {

        return "RetryContext{" +
                "featureName='" + featureName + '\'' +
                ", scenarioName='" + scenarioName + '\'' +
                ", scenarioId='" + scenarioId + '\'' +
                ", currentRetryCount=" + currentRetryCount +
                ", maxRetryCount=" + maxRetryCount +
                ", retrySuccessful=" + retrySuccessful +
                ", retryExecuted=" + retryExecuted +
                ", retrySkipped=" + retrySkipped +
                ", retryDuration=" + retryDuration +
                ", failureReason='" + failureReason + '\'' +
                '}';
    }

}