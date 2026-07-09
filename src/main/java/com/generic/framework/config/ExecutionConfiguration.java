package com.generic.framework.config;

/**
 * Execution Configuration.
 */
public final class ExecutionConfiguration {

    private ExecutionConfiguration() {
    }

    public static int threadCount() {

        return ConfigurationManager.getThreadCount();

    }

    public static int retryCount() {

        return ConfigurationManager.getRetryCount();

    }

    public static String tags() {

        return ConfigurationManager.getTags();

    }

}