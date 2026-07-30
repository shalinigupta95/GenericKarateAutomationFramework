package com.generic.framework.retry.config;

import java.time.Duration;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Global retry configuration for the framework.
 *
 * Singleton configuration loaded once during framework initialization.
 */
public final class RetryConfiguration {

    private static final RetryConfiguration INSTANCE =
            new RetryConfiguration();

    /**
     * Retry failed scenarios.
     */
    private boolean retryEnabled = true;

    /**
     * Maximum retry attempts.
     */
    private int maxRetryCount = 2;

    /**
     * Delay between retries.
     */
    private Duration retryDelay =
            Duration.ofSeconds(2);

    /**
     * Retry HTTP failures.
     */
    private boolean retryHttpFailures = true;

    /**
     * Retry timeout failures.
     */
    private boolean retryTimeoutFailures = true;

    /**
     * Retry UI failures.
     */
    private boolean retryUiFailures = true;

    /**
     * Retry assertion failures.
     */
    private boolean retryAssertionFailures = false;

    /**
     * Retry network failures.
     */
    private boolean retryNetworkFailures = true;

    /**
     * Retry unknown exceptions.
     */
    private boolean retryUnknownExceptions = false;

    /**
     * Retry only selected HTTP status codes.
     */
    private final Set<Integer> retryStatusCodes =
            new HashSet<>();

    /**
     * Retry only selected exception classes.
     */
    private final Set<Class<? extends Throwable>>
            retryExceptions =
            new HashSet<>();

    private RetryConfiguration() {

        retryStatusCodes.add(500);
        retryStatusCodes.add(502);
        retryStatusCodes.add(503);
        retryStatusCodes.add(504);
    }

    public static RetryConfiguration getInstance() {

        return INSTANCE;
    }

    public boolean isRetryEnabled() {

        return retryEnabled;
    }

    public void setRetryEnabled(
            boolean retryEnabled) {

        this.retryEnabled = retryEnabled;
    }

    public int getMaxRetryCount() {

        return maxRetryCount;
    }

    public void setMaxRetryCount(
            int maxRetryCount) {

        if (maxRetryCount < 0) {

            throw new IllegalArgumentException(
                    "Retry count cannot be negative");
        }

        this.maxRetryCount = maxRetryCount;
    }

    public Duration getRetryDelay() {

        return retryDelay;
    }

    public void setRetryDelay(
            Duration retryDelay) {

        this.retryDelay = retryDelay;
    }

    public boolean isRetryHttpFailures() {

        return retryHttpFailures;
    }

    public void setRetryHttpFailures(
            boolean retryHttpFailures) {

        this.retryHttpFailures =
                retryHttpFailures;
    }

    public boolean isRetryTimeoutFailures() {

        return retryTimeoutFailures;
    }

    public void setRetryTimeoutFailures(
            boolean retryTimeoutFailures) {

        this.retryTimeoutFailures =
                retryTimeoutFailures;
    }

    public boolean isRetryUiFailures() {

        return retryUiFailures;
    }

    public void setRetryUiFailures(
            boolean retryUiFailures) {

        this.retryUiFailures =
                retryUiFailures;
    }

    public boolean isRetryAssertionFailures() {

        return retryAssertionFailures;
    }

    public void setRetryAssertionFailures(
            boolean retryAssertionFailures) {

        this.retryAssertionFailures =
                retryAssertionFailures;
    }

    public boolean isRetryNetworkFailures() {

        return retryNetworkFailures;
    }

    public void setRetryNetworkFailures(
            boolean retryNetworkFailures) {

        this.retryNetworkFailures =
                retryNetworkFailures;
    }

    public boolean isRetryUnknownExceptions() {

        return retryUnknownExceptions;
    }

    public void setRetryUnknownExceptions(
            boolean retryUnknownExceptions) {

        this.retryUnknownExceptions =
                retryUnknownExceptions;
    }

    public Set<Integer> getRetryStatusCodes() {

        return Collections.unmodifiableSet(
                retryStatusCodes);
    }

    public void addRetryStatusCode(
            int statusCode) {

        retryStatusCodes.add(statusCode);
    }

    public void removeRetryStatusCode(
            int statusCode) {

        retryStatusCodes.remove(statusCode);
    }

    public Set<Class<? extends Throwable>>
    getRetryExceptions() {

        return Collections.unmodifiableSet(
                retryExceptions);
    }

    public void addRetryException(

            Class<? extends Throwable>
                    exceptionClass) {

        retryExceptions.add(
                exceptionClass);
    }

    public void removeRetryException(

            Class<? extends Throwable>
                    exceptionClass) {

        retryExceptions.remove(
                exceptionClass);
    }

    @Override
    public String toString() {

        return "RetryConfiguration{" +
                "retryEnabled=" + retryEnabled +
                ", maxRetryCount=" + maxRetryCount +
                ", retryDelay=" + retryDelay +
                ", retryHttpFailures=" + retryHttpFailures +
                ", retryTimeoutFailures=" + retryTimeoutFailures +
                ", retryUiFailures=" + retryUiFailures +
                ", retryAssertionFailures=" + retryAssertionFailures +
                ", retryNetworkFailures=" + retryNetworkFailures +
                ", retryUnknownExceptions=" + retryUnknownExceptions +
                ", retryStatusCodes=" + retryStatusCodes +
                '}';
    }

}