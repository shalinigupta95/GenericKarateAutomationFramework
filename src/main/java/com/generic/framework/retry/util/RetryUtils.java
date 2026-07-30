package com.generic.framework.retry.util;

import com.generic.framework.retry.context.RetryContext;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility methods for Retry Framework.
 */
public final class RetryUtils {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private RetryUtils() {
    }

    /**
     * Sleep between retry attempts.
     */
    public static void sleep(Duration duration) {

        if (duration == null || duration.isZero()) {
            return;
        }

        try {

            Thread.sleep(duration.toMillis());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(
                    "Retry delay interrupted.",
                    e);
        }
    }

    /**
     * Current timestamp.
     */
    public static String currentTimestamp() {

        return LocalDateTime.now()
                .format(DATE_TIME_FORMATTER);
    }

    /**
     * Retry attempt message.
     */
    public static String retryMessage(
            RetryContext context) {

        return String.format(

                "Retry Attempt [%d/%d] for Scenario [%s]",

                context.getCurrentRetryCount(),

                context.getMaxRetryCount(),

                context.getScenarioName()

        );
    }

    /**
     * Retry success message.
     */
    public static String retrySuccessMessage(
            RetryContext context) {

        return String.format(

                "Scenario [%s] recovered after retry attempt %d.",

                context.getScenarioName(),

                context.getCurrentRetryCount()

        );
    }

    /**
     * Retry exhausted message.
     */
    public static String retryFailureMessage(
            RetryContext context) {

        return String.format(

                "Scenario [%s] failed after %d retry attempts.",

                context.getScenarioName(),

                context.getCurrentRetryCount()

        );
    }

    /**
     * Format duration.
     */
    public static String formatDuration(
            Duration duration) {

        if (duration == null) {
            return "0 ms";
        }

        long millis =
                duration.toMillis();

        if (millis < 1000) {
            return millis + " ms";
        }

        long seconds =
                millis / 1000;

        long remainingMillis =
                millis % 1000;

        return seconds + "." +
                remainingMillis +
                " sec";
    }

}