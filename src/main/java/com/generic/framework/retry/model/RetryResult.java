package com.generic.framework.retry.model;

import java.io.Serializable;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Stores retry execution statistics for the complete test execution.
 */
public final class RetryResult implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Total retry attempts executed.
     */
    private final AtomicInteger totalRetryAttempts =
            new AtomicInteger();

    /**
     * Total scenarios retried.
     */
    private final AtomicInteger totalRetriedScenarios =
            new AtomicInteger();

    /**
     * Retry successful scenarios.
     */
    private final AtomicInteger successfulRetries =
            new AtomicInteger();

    /**
     * Retry failed scenarios.
     */
    private final AtomicInteger failedRetries =
            new AtomicInteger();

    /**
     * Retry skipped scenarios.
     */
    private final AtomicInteger skippedRetries =
            new AtomicInteger();

    /**
     * Retry exhausted scenarios.
     */
    private final AtomicInteger exhaustedRetries =
            new AtomicInteger();

    /**
     * Total retry execution duration.
     */
    private Duration totalRetryDuration =
            Duration.ZERO;

    public RetryResult() {
    }

    public void incrementRetryAttempts() {
        totalRetryAttempts.incrementAndGet();
    }

    public void incrementRetriedScenarios() {
        totalRetriedScenarios.incrementAndGet();
    }

    public void incrementSuccessfulRetries() {
        successfulRetries.incrementAndGet();
    }

    public void incrementFailedRetries() {
        failedRetries.incrementAndGet();
    }

    public void incrementSkippedRetries() {
        skippedRetries.incrementAndGet();
    }

    public void incrementExhaustedRetries() {
        exhaustedRetries.incrementAndGet();
    }

    public int getTotalRetryAttempts() {
        return totalRetryAttempts.get();
    }

    public int getTotalRetriedScenarios() {
        return totalRetriedScenarios.get();
    }

    public int getSuccessfulRetries() {
        return successfulRetries.get();
    }

    public int getFailedRetries() {
        return failedRetries.get();
    }

    public int getSkippedRetries() {
        return skippedRetries.get();
    }

    public int getExhaustedRetries() {
        return exhaustedRetries.get();
    }

    public Duration getTotalRetryDuration() {
        return totalRetryDuration;
    }

    public void setTotalRetryDuration(
            Duration totalRetryDuration) {

        this.totalRetryDuration =
                totalRetryDuration;
    }

    /**
     * Overall retry success percentage.
     */
    public double getRetrySuccessPercentage() {

        if (totalRetriedScenarios.get() == 0) {
            return 0.0;
        }

        return ((double) successfulRetries.get()
                / totalRetriedScenarios.get()) * 100.0;
    }

    /**
     * Reset retry statistics.
     */
    public void reset() {

        totalRetryAttempts.set(0);

        totalRetriedScenarios.set(0);

        successfulRetries.set(0);

        failedRetries.set(0);

        skippedRetries.set(0);

        exhaustedRetries.set(0);

        totalRetryDuration =
                Duration.ZERO;
    }

    @Override
    public String toString() {

        return "RetryResult{" +
                "totalRetryAttempts=" + totalRetryAttempts.get() +
                ", totalRetriedScenarios=" + totalRetriedScenarios.get() +
                ", successfulRetries=" + successfulRetries.get() +
                ", failedRetries=" + failedRetries.get() +
                ", skippedRetries=" + skippedRetries.get() +
                ", exhaustedRetries=" + exhaustedRetries.get() +
                ", retrySuccessPercentage=" + getRetrySuccessPercentage() +
                ", totalRetryDuration=" + totalRetryDuration +
                '}';
    }

}