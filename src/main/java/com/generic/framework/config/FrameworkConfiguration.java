package com.generic.framework.config;

/**
 * Central Framework Configuration.
 *
 * Provides strongly typed getters so that the framework
 * never uses property names directly.
 */
public final class FrameworkConfiguration {

    private FrameworkConfiguration() {
    }

    public static String getApplicationUrl() {
        return EnvironmentManager.get("application.url");
    }

    public static String getApiBaseUrl() {
        return EnvironmentManager.get("api.base.url");
    }

    public static String getUsername() {
        return EnvironmentManager.get("username");
    }

    public static String getPassword() {
        return EnvironmentManager.get("password");
    }

    public static int getConnectionTimeout() {
        return Integer.parseInt(
                EnvironmentManager.get("connection.timeout"));
    }

    public static int getReadTimeout() {
        return Integer.parseInt(
                EnvironmentManager.get("read.timeout"));
    }

}