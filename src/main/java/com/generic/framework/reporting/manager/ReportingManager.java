package com.generic.framework.reporting.manager;

import com.aventstack.extentreports.ExtentTest;
import com.generic.framework.core.FrameworkContext;
import com.generic.framework.enums.ScenarioStatus;
import com.generic.framework.reporting.context.ExecutionStatistics;
import com.generic.framework.reporting.context.ScenarioResult;
import com.generic.framework.reporting.listener.ExtentTestManager;

public final class ReportingManager {

    private ReportingManager() {
    }

    public static void initialize() {

        FrameworkContext frameworkContext =
                FrameworkContext.getInstance();

        ReportManager
                .getContext()
                .initialize(
                        frameworkContext.getExecutionId(),
                        frameworkContext
                                .getEnvironmentConfig()
                                .getEnvironment(),
                        frameworkContext
                                .getBrowserConfig()
                                .getBrowser());

        ExtentManager.getInstance();
    }

    public static void startScenario(
            String featureName,
            String scenarioName) {

        ExtentTest test =
                ExtentManager.startScenario(
                        featureName,
                        scenarioName);

        ExtentTestManager.setTest(
                test);
    }

    public static void completeScenario(
            ScenarioResult scenario) {

        ExecutionStatistics statistics =
                ReportManager
                        .getExecutionModel()
                        .getStatistics();

        statistics.incrementScenarios();

        switch (scenario.getStatus()) {

            case PASSED ->
                    statistics.incrementPassed();

            case FAILED ->
                    statistics.incrementFailed();

            case SKIPPED ->
                    statistics.incrementSkipped();
        }

        statistics.setTotalRetries(
                statistics.getTotalRetries()
                        + scenario.getRetryCount());

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            switch (scenario.getStatus()) {

                case PASSED ->
                        test.pass(
                                "Scenario Passed");

                case FAILED ->
                        test.fail(
                                "Scenario Failed");

                case SKIPPED ->
                        test.skip(
                                "Scenario Skipped");
            }
        }

        ExtentTestManager.unload();
    }

    public static void pass(
            String message) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.pass(message);
        }
    }

    public static void fail(
            String message) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.fail(message);
        }
    }

    public static void info(
            String message) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.info(message);
        }
    }

    public static void warning(
            String message) {

        ExtentTest test =
                ExtentTestManager.getTest();

        if (test != null) {

            test.warning(message);
        }
    }

    public static void flush() {

        ReportManager.complete();

        ExtentManager.flush();
    }
}