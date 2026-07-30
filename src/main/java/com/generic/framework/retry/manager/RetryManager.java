package com.generic.framework.retry.manager;

import com.generic.framework.retry.config.RetryConfiguration;
import com.generic.framework.retry.context.RetryContext;
import com.generic.framework.retry.model.RetryResult;
import com.generic.framework.retry.strategy.DefaultRetryStrategy;
import com.generic.framework.retry.strategy.RetryStrategy;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Central retry manager.
 *
 * Thread-safe implementation.
 */
public final class RetryManager {

    private static final RetryManager INSTANCE =
            new RetryManager();

    /**
     * Retry strategy.
     */
    private final RetryStrategy retryStrategy =
            new DefaultRetryStrategy();

    /**
     * Retry configuration.
     */
    private final RetryConfiguration configuration =
            RetryConfiguration.getInstance();

    /**
     * Retry statistics.
     */
    private final RetryResult retryResult =
            new RetryResult();

    /**
     * Retry context per executing thread.
     */
    private final ConcurrentMap<Long, RetryContext>
            contextMap =
            new ConcurrentHashMap<>();

    private RetryManager() {
    }

    public static RetryManager getInstance() {

        return INSTANCE;
    }

    /**
     * Creates retry context for current thread.
     */
    public RetryContext createContext(
            String featureName,
            String scenarioName,
            int maxRetryCount) {

        RetryContext context =
                new RetryContext();

        context.setFeatureName(
                featureName);

        context.setScenarioName(
                scenarioName);

        context.setScenarioId(
                featureName + "::" + scenarioName);

        context.setMaxRetryCount(
                maxRetryCount);

        contextMap.put(
                Thread.currentThread().getId(),
                context);

        return context;
    }

    /**
     * Returns current retry context.
     */
    public RetryContext getContext() {

        return contextMap.get(
                Thread.currentThread().getId());
    }

    /**
     * Removes retry context.
     */
    public void removeContext() {

        contextMap.remove(
                Thread.currentThread().getId());
    }

    /**
     * Determines whether retry should happen.
     */
    public boolean shouldRetry(
            Throwable throwable) {

        RetryContext context =
                getContext();

        if (context == null) {

            return false;
        }

        return retryStrategy.shouldRetry(
                context,
                throwable);
    }

    /**
     * Executes retry bookkeeping.
     */
    public void beforeRetry() {

        RetryContext context =
                getContext();

        if (context == null) {

            return;
        }

        context.incrementRetryCount();

        context.startRetry();

        retryResult.incrementRetryAttempts();

        retryResult.incrementRetriedScenarios();
    }

    /**
     * Retry completed successfully.
     */
    public void retrySucceeded() {

        RetryContext context =
                getContext();

        if (context == null) {

            return;
        }

        context.finishRetry();

        context.setRetrySuccessful(true);

        retryResult.incrementSuccessfulRetries();

        updateDuration(
                context.getRetryDuration());
    }

    /**
     * Retry failed.
     */
    public void retryFailed() {

        RetryContext context =
                getContext();

        if (context == null) {

            return;
        }

        context.finishRetry();

        retryResult.incrementFailedRetries();

        updateDuration(
                context.getRetryDuration());

        if (!context.canRetry()) {

            retryResult.incrementExhaustedRetries();
        }
    }

    /**
     * Retry skipped.
     */
    public void retrySkipped() {

        RetryContext context =
                getContext();

        if (context == null) {

            return;
        }

        context.setRetrySkipped(true);

        retryResult.incrementSkippedRetries();
    }

    /**
     * Wait between retries.
     */
    public void waitBeforeRetry() {

        Duration delay =
                configuration.getRetryDelay();

        if (delay == null ||
                delay.isZero()) {

            return;
        }

        try {

            Thread.sleep(
                    delay.toMillis());

        } catch (InterruptedException e) {

            Thread.currentThread()
                    .interrupt();
        }
    }

    /**
     * Returns retry statistics.
     */
    public RetryResult getRetryResult() {

        return retryResult;
    }

    /**
     * Reset retry statistics.
     */
    public void reset() {

        retryResult.reset();

        contextMap.clear();
    }

    /**
     * Adds retry duration.
     */
    private void updateDuration(
            Duration duration) {

        retryResult.setTotalRetryDuration(

                retryResult
                        .getTotalRetryDuration()
                        .plus(duration));
    }

    /**
     * Framework shutdown hook.
     */
    public void shutdown() {

        reset();
    }

}