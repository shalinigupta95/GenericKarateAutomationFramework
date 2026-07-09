package com.generic.framework.lifecycle;

import com.generic.framework.core.FrameworkContext;
import com.generic.framework.core.FrameworkInitializer;
import com.generic.framework.enums.ScenarioStatus;
import com.generic.framework.execution.ExecutionContext;
import com.generic.framework.execution.ExecutionContextManager;
import com.generic.framework.logger.FrameworkLogger;
import com.generic.framework.logger.LogCleanupManager;
import com.generic.framework.logger.MDCUtils;

import java.time.LocalDateTime;

public final class FrameworkLifecycleManager {

    private FrameworkLifecycleManager() {
    }

    /**
     * Executes once before the entire test suite.
     */
    public static void beforeSuite() {

        FrameworkLogger.info("======================================================");
        FrameworkLogger.info("Framework Initialization Started");
        FrameworkLogger.info("======================================================");

        FrameworkInitializer.initialize();

        LogCleanupManager.cleanupLogs();

        FrameworkLogger.info("Framework Initialization Completed");
        FrameworkLogger.info("======================================================");
    }

    /**
     * Executes once after the entire suite.
     */
    public static void afterSuite() {

        FrameworkLogger.info("======================================================");
        FrameworkLogger.info("Framework Execution Completed");
        FrameworkLogger.info("======================================================");

        MDCUtils.clear();
    }

    /**
     * Executes before every scenario.
     */
    public static void beforeScenario(String featureName,
                                      String scenarioName) {

        FrameworkContext frameworkContext = FrameworkContext.getInstance();

        ExecutionContext executionContext =
                ExecutionContextManager.getContext();

        executionContext.setFeatureName(featureName);
        executionContext.setScenarioName(scenarioName);
        executionContext.setExecutionId(frameworkContext.getExecutionId());
        executionContext.setRetryCount(0);
        executionContext.setStartTime(LocalDateTime.now());

        FrameworkLogger.info("------------------------------------------------------");
        FrameworkLogger.info("Feature      : {}", featureName);
        FrameworkLogger.info("Scenario     : {}", scenarioName);
        FrameworkLogger.info("Environment  : {}",
                frameworkContext.getEnvironmentConfig().getEnvironment());
        FrameworkLogger.info("Browser      : {}",
                frameworkContext.getBrowserConfig().getBrowser());
        FrameworkLogger.info("Execution Id : {}",
                frameworkContext.getExecutionId());
        FrameworkLogger.info("Thread       : {}",
                Thread.currentThread().getName());
        FrameworkLogger.info("------------------------------------------------------");
    }

    /**
     * Executes after every scenario.
     */
    public static void afterScenario(
            ScenarioStatus scenarioStatus) {

        ExecutionContext executionContext =
                ExecutionContextManager.getContext();

        executionContext.setScenarioStatus(scenarioStatus);
        executionContext.setEndTime(LocalDateTime.now());

        FrameworkLogger.info("------------------------------------------------------");
        FrameworkLogger.info("Scenario     : {}",
                executionContext.getScenarioName());
        FrameworkLogger.info(
                "Status : {}",
                scenarioStatus);
        FrameworkLogger.info("End Time     : {}",
                executionContext.getEndTime());
        FrameworkLogger.info("------------------------------------------------------");

        ExecutionContextManager.clear();
    }
}