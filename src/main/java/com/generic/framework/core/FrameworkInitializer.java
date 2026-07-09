package com.generic.framework.core;

import com.generic.framework.config.ConfigurationManager;
import com.generic.framework.config.EnvironmentManager;
import com.generic.framework.config.FrameworkConfiguration;
import com.generic.framework.constants.FrameworkConstants;
import com.generic.framework.model.config.BrowserConfig;
import com.generic.framework.model.config.EnvironmentConfig;
import com.generic.framework.model.config.ExecutionConfig;
import com.generic.framework.model.config.ReportConfig;
import com.generic.framework.logger.MDCUtils;
import com.generic.framework.logger.LogFileManager;

import java.time.LocalDateTime;

/**
 * Initializes the FrameworkContext.
 */
public final class FrameworkInitializer {

    private FrameworkInitializer() {
    }

    public static void initialize() {

        FrameworkContext context = FrameworkContext.getInstance();
        if (context.isInitialized()) {
            return;
        }

        // Load environment properties
        EnvironmentManager.loadEnvironment();

        // Environment Configuration
        EnvironmentConfig environmentConfig = new EnvironmentConfig();
        environmentConfig.setEnvironment(ConfigurationManager.getEnvironment());
        environmentConfig.setApplicationUrl(FrameworkConfiguration.getApplicationUrl());
        environmentConfig.setApiBaseUrl(FrameworkConfiguration.getApiBaseUrl());
        environmentConfig.setUsername(FrameworkConfiguration.getUsername());
        environmentConfig.setPassword(FrameworkConfiguration.getPassword());
        environmentConfig.setConnectionTimeout(FrameworkConfiguration.getConnectionTimeout());
        environmentConfig.setReadTimeout(FrameworkConfiguration.getReadTimeout());

        // Browser Configuration
        BrowserConfig browserConfig = new BrowserConfig();
        browserConfig.setBrowser(ConfigurationManager.getBrowser());
        browserConfig.setHeadless(ConfigurationManager.isHeadless());

        // Execution Configuration
        ExecutionConfig executionConfig = new ExecutionConfig();
        executionConfig.setThreads(ConfigurationManager.getThreadCount());
        executionConfig.setRetry(ConfigurationManager.getRetryCount());
        executionConfig.setTags(ConfigurationManager.getTags());

        // Report Configuration
        ReportConfig reportConfig = new ReportConfig();
        reportConfig.setReportFolder(FrameworkConstants.REPORT_FOLDER);
        reportConfig.setScreenshotFolder(FrameworkConstants.SCREENSHOT_FOLDER);
        reportConfig.setLogFolder(FrameworkConstants.LOG_FOLDER);

        // Store in Context
        context.setEnvironmentConfig(environmentConfig);
        context.setBrowserConfig(browserConfig);
        context.setExecutionConfig(executionConfig);
        context.setReportConfig(reportConfig);
        context.setExecutionTime(LocalDateTime.now());
        String executionId = java.time.LocalDateTime.now()
                .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        context.setExecutionId(executionId);
        MDCUtils.initialize(
                environmentConfig.getEnvironment(),
                browserConfig.getBrowser(),
                executionId
        );
//        LogCleanupManager.cleanupLogs();
        LogFileManager.createExecutionLogFile();

        context.setInitialized(true);
    }
}