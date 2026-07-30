package com.generic.framework.retry.strategy;

import com.generic.framework.retry.config.RetryConfiguration;
import com.generic.framework.retry.context.RetryContext;

import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Set;
import java.util.concurrent.TimeoutException;

/**
 * Default retry strategy for Karate framework.
 */
public final class DefaultRetryStrategy
        implements RetryStrategy {

    private final RetryConfiguration configuration =
            RetryConfiguration.getInstance();

    @Override
    public boolean shouldRetry(
            RetryContext retryContext,
            Throwable throwable) {

        if (!configuration.isRetryEnabled()) {
            return false;
        }

        if (throwable == null) {
            return false;
        }

        if (!retryContext.canRetry()) {
            return false;
        }

        retryContext.setFailureReason(
                throwable.getClass().getSimpleName());

        retryContext.setException(throwable);

        /*
         * Retry user configured exceptions first.
         */
        Set<Class<? extends Throwable>> configuredExceptions =
                configuration.getRetryExceptions();

        for (Class<? extends Throwable> exception :
                configuredExceptions) {

            if (exception.isAssignableFrom(
                    throwable.getClass())) {

                return true;
            }
        }

        /*
         * Network failures
         */
        if (configuration.isRetryNetworkFailures()) {

            if (throwable instanceof ConnectException) {
                return true;
            }

            if (throwable instanceof UnknownHostException) {
                return true;
            }

            if (throwable instanceof SocketException) {
                return true;
            }
        }

        /*
         * Timeout failures
         */
        if (configuration.isRetryTimeoutFailures()) {

            if (throwable instanceof TimeoutException) {
                return true;
            }

            if (throwable instanceof SocketTimeoutException) {
                return true;
            }
        }

        /*
         * UI Driver failures
         */
        if (configuration.isRetryUiFailures()) {

            String message =
                    throwable.getMessage();

            if (message != null) {

                String lower =
                        message.toLowerCase();

                if (lower.contains("timeout")) {
                    return true;
                }

                if (lower.contains("stale")) {
                    return true;
                }

                if (lower.contains("element click intercepted")) {
                    return true;
                }

                if (lower.contains("element not interactable")) {
                    return true;
                }

                if (lower.contains("session deleted")) {
                    return true;
                }

                if (lower.contains("connection refused")) {
                    return true;
                }

                if (lower.contains("browser disconnected")) {
                    return true;
                }
            }
        }

        /*
         * Assertion failures
         */
        if (configuration.isRetryAssertionFailures()) {

            if (throwable instanceof AssertionError) {
                return true;
            }
        }

        /*
         * Unknown exceptions
         */
        if (configuration.isRetryUnknownExceptions()) {
            return true;
        }

        return false;
    }

}