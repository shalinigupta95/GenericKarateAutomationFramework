package com.generic.framework.reporting.context;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Overall execution summary.
 */
public class ExecutionSummary implements Serializable {

    private static final long serialVersionUID = 1L;

    private String executionId;

    private String environment;

    private String browser;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Duration executionDuration;

    private String extentReportPath;

    private String karateReportPath;

    private String dashboardPath;

    private String summaryPath;

    private ExecutionStatistics statistics;

    public ExecutionSummary() {
        this.statistics = new ExecutionStatistics();
    }

    public String getExecutionId() {
        return executionId;
    }

    public void setExecutionId(String executionId) {
        this.executionId = executionId;
    }

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }

    public String getBrowser() {
        return browser;
    }

    public void setBrowser(String browser) {
        this.browser = browser;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Duration getExecutionDuration() {
        return executionDuration;
    }

    public void setExecutionDuration(Duration executionDuration) {
        this.executionDuration = executionDuration;
    }

    public String getExtentReportPath() {
        return extentReportPath;
    }

    public void setExtentReportPath(String extentReportPath) {
        this.extentReportPath = extentReportPath;
    }

    public String getKarateReportPath() {
        return karateReportPath;
    }

    public void setKarateReportPath(String karateReportPath) {
        this.karateReportPath = karateReportPath;
    }

    public String getDashboardPath() {
        return dashboardPath;
    }

    public void setDashboardPath(String dashboardPath) {
        this.dashboardPath = dashboardPath;
    }

    public String getSummaryPath() {
        return summaryPath;
    }

    public void setSummaryPath(String summaryPath) {
        this.summaryPath = summaryPath;
    }

    public ExecutionStatistics getStatistics() {
        return statistics;
    }

    public void setStatistics(ExecutionStatistics statistics) {
        this.statistics = statistics;
    }

    public void completeExecution() {

        this.endTime = LocalDateTime.now();

        if (startTime != null) {
            this.executionDuration =
                    Duration.between(startTime, endTime);
        }
    }
}