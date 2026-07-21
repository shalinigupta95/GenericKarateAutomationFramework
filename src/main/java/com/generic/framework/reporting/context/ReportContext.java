package com.generic.framework.reporting.context;

import java.time.LocalDateTime;

/**
 * Runtime reporting context.
 */
public final class ReportContext {

    private static final ReportContext INSTANCE =
            new ReportContext();

    private String executionId;

    private String environment;

    private String browser;

    private String executionFolder;

    private String extentReportPath;

    private String karateReportPath;

    private String dashboardPath;

    private String executionSummaryPath;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private ExecutionModel executionModel;

    private ReportContext() {
    }

    public static ReportContext getInstance() {
        return INSTANCE;
    }

    public void initialize(
            String executionId,
            String environment,
            String browser) {

        this.executionId = executionId;

        this.environment = environment;

        this.browser = browser;

        this.startTime =
                LocalDateTime.now();

        this.executionModel =
                new ExecutionModel();

        this.executionModel
                .setExecutionId(executionId);

        this.executionModel
                .setEnvironment(environment);

        this.executionModel
                .setBrowser(browser);

        this.executionModel
                .setStartTime(startTime);
    }

    public String getExecutionId() {
        return executionId;
    }

    public String getEnvironment() {
        return environment;
    }

    public String getBrowser() {
        return browser;
    }

    public String getExecutionFolder() {
        return executionFolder;
    }

    public void setExecutionFolder(
            String executionFolder) {

        this.executionFolder =
                executionFolder;
    }

    public String getExtentReportPath() {
        return extentReportPath;
    }

    public void setExtentReportPath(
            String extentReportPath) {

        this.extentReportPath =
                extentReportPath;
    }

    public String getKarateReportPath() {
        return karateReportPath;
    }

    public void setKarateReportPath(
            String karateReportPath) {

        this.karateReportPath =
                karateReportPath;
    }

    public String getDashboardPath() {
        return dashboardPath;
    }

    public void setDashboardPath(
            String dashboardPath) {

        this.dashboardPath =
                dashboardPath;
    }

    public String getExecutionSummaryPath() {
        return executionSummaryPath;
    }

    public void setExecutionSummaryPath(
            String executionSummaryPath) {

        this.executionSummaryPath =
                executionSummaryPath;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public ExecutionModel getExecutionModel() {
        return executionModel;
    }

    public void complete() {

        endTime =
                LocalDateTime.now();

        if (executionModel != null) {

            executionModel
                    .completeExecution();
        }
    }
}