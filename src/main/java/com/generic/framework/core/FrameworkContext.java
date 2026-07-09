package com.generic.framework.core;

import com.generic.framework.model.config.BrowserConfig;
import com.generic.framework.model.config.EnvironmentConfig;
import com.generic.framework.model.config.ExecutionConfig;
import com.generic.framework.model.config.ReportConfig;

import java.time.LocalDateTime;

public final class FrameworkContext {

    private static final FrameworkContext INSTANCE = new FrameworkContext();

    private EnvironmentConfig environmentConfig;
    private BrowserConfig browserConfig;
    private ExecutionConfig executionConfig;
    private ReportConfig reportConfig;
    private LocalDateTime executionTime;
    private boolean initialized = false;
    private String executionLogFile;
    private String executionId;

    public String getExecutionId() {
        return executionId;
    }

    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    public boolean isInitialized() {
        return initialized;
    }

    public void setInitialized(boolean initialized) {
        this.initialized = initialized;
    }
    public String getExecutionLogFile() {
        return executionLogFile;
    }

    public void setExecutionLogFile(String executionLogFile) {
        this.executionLogFile = executionLogFile;
    }

    private FrameworkContext() {
    }

    public static FrameworkContext getInstance() {
        return INSTANCE;
    }

    public EnvironmentConfig getEnvironmentConfig() {
        return environmentConfig;
    }

    public void setEnvironmentConfig(EnvironmentConfig environmentConfig) {
        this.environmentConfig = environmentConfig;
    }

    public BrowserConfig getBrowserConfig() {
        return browserConfig;
    }

    public void setBrowserConfig(BrowserConfig browserConfig) {
        this.browserConfig = browserConfig;
    }

    public ExecutionConfig getExecutionConfig() {
        return executionConfig;
    }

    public void setExecutionConfig(ExecutionConfig executionConfig) {
        this.executionConfig = executionConfig;
    }

    public ReportConfig getReportConfig() {
        return reportConfig;
    }

    public void setReportConfig(ReportConfig reportConfig) {
        this.reportConfig = reportConfig;
    }

    public LocalDateTime getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(LocalDateTime executionTime) {
        this.executionTime = executionTime;
    }
}