package com.generic.framework.reporting.context;

import java.io.Serializable;

/**
 * Overall execution statistics.
 */
public class ExecutionStatistics
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private int totalFeatures;

    private int totalScenarios;

    private int passedScenarios;

    private int failedScenarios;

    private int skippedScenarios;

    private int totalRetries;

    public int getTotalFeatures() {
        return totalFeatures;
    }

    public void setTotalFeatures(
            int totalFeatures) {

        this.totalFeatures = totalFeatures;
    }

    public int getTotalScenarios() {
        return totalScenarios;
    }

    public void setTotalScenarios(
            int totalScenarios) {

        this.totalScenarios = totalScenarios;
    }

    public int getPassedScenarios() {
        return passedScenarios;
    }

    public void setPassedScenarios(
            int passedScenarios) {

        this.passedScenarios = passedScenarios;
    }

    public int getFailedScenarios() {
        return failedScenarios;
    }

    public void setFailedScenarios(
            int failedScenarios) {

        this.failedScenarios = failedScenarios;
    }

    public int getSkippedScenarios() {
        return skippedScenarios;
    }

    public void setSkippedScenarios(
            int skippedScenarios) {

        this.skippedScenarios = skippedScenarios;
    }

    public int getTotalRetries() {
        return totalRetries;
    }

    public void setTotalRetries(
            int totalRetries) {

        this.totalRetries = totalRetries;
    }

    public void incrementFeatures() {
        totalFeatures++;
    }

    public void incrementScenarios() {
        totalScenarios++;
    }

    public void incrementPassed() {
        passedScenarios++;
    }

    public void incrementFailed() {
        failedScenarios++;
    }

    public void incrementSkipped() {
        skippedScenarios++;
    }

    public double getPassPercentage() {

        if (totalScenarios == 0) {
            return 0.0;
        }

        return ((double) passedScenarios
                / totalScenarios) * 100;
    }
}