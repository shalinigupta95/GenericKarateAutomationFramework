package com.generic.framework.config;

import com.generic.framework.constants.FrameworkConstants;
import com.generic.framework.exceptions.ConfigurationException;

import java.util.Properties;

/**
 * Loads environment-specific properties.
 */
public final class EnvironmentManager {

    private static volatile Properties environmentProperties;

    private EnvironmentManager() {
    }

    public static void loadEnvironment() {

        if (environmentProperties != null) {
            return;
        }

        synchronized (EnvironmentManager.class) {

            if (environmentProperties == null) {

                String environment = ConfigurationManager.getEnvironment();

                String propertyFile = FrameworkConstants.getEnvironmentFile(environment);

                environmentProperties = PropertyLoader.load(propertyFile);
            }
        }
    }

    public static String get(String key) {

        if (environmentProperties == null) {
            loadEnvironment();
        }

        String value = environmentProperties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new ConfigurationException(
                    "Missing required property : " + key
            );
        }

        return value.trim();
    }

}