package com.generic.framework.retry.strategy;

import com.generic.framework.retry.context.RetryContext;

/**
 * Defines the retry decision contract.
 *
 * Different retry strategies can be implemented
 * without modifying RetryManager.
 */
@FunctionalInterface
public interface RetryStrategy {

    /**
     * Determines whether retry should happen.
     *
     * @param retryContext Current retry context
     * @param throwable Failure that occurred
     *
     * @return true if retry should happen
     */
    boolean shouldRetry(
            RetryContext retryContext,
            Throwable throwable);

}