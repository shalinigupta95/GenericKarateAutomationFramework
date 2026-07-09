package com.generic.framework.bridge;

import com.generic.framework.config.FrameworkConfiguration;
import com.generic.framework.core.FrameworkContext;

import java.util.HashMap;
import java.util.Map;

/**
 * Bridge between Java configuration and Karate.
 *
 * Converts framework configuration into a Map
 * which Karate can directly consume.
 */
public class KarateConfigBridge {

    public Map<String, Object> getConfiguration() {

        FrameworkContext context = FrameworkContext.getInstance();
        Map<String, Object> config = new HashMap<>();

        config.put("environment",  context.getEnvironmentConfig().getEnvironment());

        config.put("browser", context.getBrowserConfig().getBrowser());

        config.put("headless", context.getBrowserConfig().isHeadless());

        config.put("threads", context.getExecutionConfig().getThreads());

        config.put("retry", context.getExecutionConfig().getRetry());

        config.put("tags", context.getExecutionConfig().getTags());

        config.put("applicationUrl",
                FrameworkConfiguration.getApplicationUrl());

        config.put("apiBaseUrl",
                FrameworkConfiguration.getApiBaseUrl());

        config.put("username",
                FrameworkConfiguration.getUsername());

        config.put("password",
                FrameworkConfiguration.getPassword());

        config.put("connectionTimeout",
                FrameworkConfiguration.getConnectionTimeout());

        config.put("readTimeout",
                FrameworkConfiguration.getReadTimeout());

        return config;

    }

}