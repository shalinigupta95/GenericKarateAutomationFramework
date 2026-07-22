package com.generic.framework.lifecycle;

import com.generic.framework.core.FrameworkContext;
import com.generic.framework.core.FrameworkInitializer;
import com.generic.framework.enums.ScenarioStatus;
import com.generic.framework.execution.ExecutionContext;
import com.generic.framework.execution.ExecutionContextManager;
import com.generic.framework.logger.FrameworkLogger;
import com.generic.framework.logger.LogCleanupManager;
import com.generic.framework.logger.MDCUtils;
import com.generic.framework.reporting.context.ScenarioResult;
import com.generic.framework.reporting.manager.DashboardManager;
import com.generic.framework.reporting.manager.HistoryManager;
import com.generic.framework.reporting.manager.KarateReportManager;
import com.generic.framework.reporting.manager.ReportingManager;

import java.time.Duration;
import java.time.LocalDateTime;

public final class FrameworkLifecycleManager {

    private FrameworkLifecycleManager() {
    }

    public static void beforeSuite() {

        FrameworkLogger.info(
                "======================================================");

        FrameworkLogger.info(
                "Framework Initialization Started");

        FrameworkInitializer.initialize();

        LogCleanupManager.cleanupLogs();

        ReportingManager.initialize();

        FrameworkLogger.info(
                "Framework Initialization Completed");

        FrameworkLogger.info(
                "======================================================");
    }

    public static void afterSuite() {

        FrameworkLogger.info(
                "Framework Execution Completed");

        HistoryManager.save();
        DashboardManager.generate();

        ReportingManager.flush();

        MDCUtils.clear();

        FrameworkLogger.info(
                "======================================================");
    }

    public static void beforeScenario(
            String featureName,
            String scenarioName) {

        FrameworkContext frameworkContext =
                FrameworkContext.getInstance();

        ExecutionContext context =
                ExecutionContextManager
                        .getContext();

        context.setFeatureName(
                featureName);

        context.setScenarioName(
                scenarioName);

        context.setExecutionId(
                frameworkContext.getExecutionId());

        context.setRetryCount(0);

        context.setStartTime(
                LocalDateTime.now());

        ReportingManager.startScenario(
                featureName,
                scenarioName);

        FrameworkLogger.info(
                "Feature: {}",
                featureName);

        FrameworkLogger.info(
                "Scenario: {}",
                scenarioName);
    }

    public static void afterScenario(
            ScenarioStatus status) {

        ExecutionContext context =
                ExecutionContextManager
                        .getContext();

        LocalDateTime endTime =
                LocalDateTime.now();

        ScenarioResult result =
                new ScenarioResult();

        result.setExecutionId(
                context.getExecutionId());

        result.setFeatureName(
                context.getFeatureName());

        result.setScenarioName(
                context.getScenarioName());

        result.setStatus(status);

        result.setRetryCount(
                context.getRetryCount());

        result.setStartTime(
                context.getStartTime());

        result.setEndTime(
                endTime);

        result.setExecutionDuration(
                Duration.between(
                        context.getStartTime(),
                        endTime));

        result.setThreadName(
                Thread.currentThread()
                        .getName());

        ReportingManager
                .completeScenario(
                        result);

        ExecutionContextManager.clear();
    }
}