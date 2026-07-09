package com.generic.framework.model.config;

public class ReportConfig {

    private String reportFolder;
    private String screenshotFolder;
    private String logFolder;

    public String getReportFolder() {
        return reportFolder;
    }

    public void setReportFolder(String reportFolder) {
        this.reportFolder = reportFolder;
    }

    public String getScreenshotFolder() {
        return screenshotFolder;
    }

    public void setScreenshotFolder(String screenshotFolder) {
        this.screenshotFolder = screenshotFolder;
    }

    public String getLogFolder() {
        return logFolder;
    }

    public void setLogFolder(String logFolder) {
        this.logFolder = logFolder;
    }
}