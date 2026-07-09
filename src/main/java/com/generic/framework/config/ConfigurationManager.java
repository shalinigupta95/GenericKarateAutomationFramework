package com.generic.framework.config;

import com.generic.framework.constants.FrameworkConstants;

/**
 * Central configuration manager.
 * Reads JVM system properties and returns default values
 * when properties are not supplied.
 */
public final class ConfigurationManager {

    private ConfigurationManager() {
    }

    public static String getEnvironment() {
        return System.getProperty(
                FrameworkConstants.ENV,
                FrameworkConstants.DEFAULT_ENV);
    }

    public static String getBrowser() {
        return System.getProperty(
                FrameworkConstants.BROWSER,
                FrameworkConstants.DEFAULT_BROWSER);
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
                System.getProperty(
                        FrameworkConstants.HEADLESS,
                        String.valueOf(FrameworkConstants.DEFAULT_HEADLESS)
                )
        );
    }

    public static int getThreadCount() {
        return Integer.parseInt(
                System.getProperty(
                        FrameworkConstants.THREADS,
                        String.valueOf(FrameworkConstants.DEFAULT_THREADS)
                )
        );
    }

    public static int getRetryCount() {
        return Integer.parseInt(
                System.getProperty(
                        FrameworkConstants.RETRY,
                        String.valueOf(FrameworkConstants.DEFAULT_RETRY)
                )
        );
    }

    public static String getTags() {
        return System.getProperty(
                FrameworkConstants.TAGS,
                ""
        );
    }

}