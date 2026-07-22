package com.generic.framework.reporting.manager;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.generic.framework.core.FrameworkContext;
import com.generic.framework.exceptions.ReportException;
import com.generic.framework.reporting.configuration.ReportConfiguration;
import com.generic.framework.reporting.constants.ReportConstants;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ExtentManager {

    private static ExtentReports extent;

    private static final ThreadLocal<ExtentTest>
            FEATURE_TEST =
            new ThreadLocal<>();

    private ExtentManager() {
    }

    public static synchronized ExtentReports
    getInstance() {

        if (extent == null) {

            Path reportDirectory =
                    Paths.get(
                            ReportConstants.REPORT_ROOT,
                            ReportConstants.EXTENT_FOLDER);

            try {

                Files.createDirectories(
                        reportDirectory);

            } catch (IOException e) {

                throw new ReportException(
                        "Unable to create report directory",
                        e);
            }

            Path reportFile =
                    reportDirectory.resolve(
                            ReportConstants.EXTENT_REPORT);

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(
                            reportFile.toString());

            reporter.config()
                    .setReportName(
                            ReportConfiguration.REPORT_NAME);

            reporter.config()
                    .setDocumentTitle(
                            ReportConfiguration.DOCUMENT_TITLE);

            extent =
                    new ExtentReports();

            extent.attachReporter(
                    reporter);

            FrameworkContext context =
                    FrameworkContext.getInstance();

            extent.setSystemInfo(
                    "Framework",
                    ReportConfiguration.FRAMEWORK_NAME);

            extent.setSystemInfo(
                    "Version",
                    ReportConfiguration.FRAMEWORK_VERSION);

            extent.setSystemInfo(
                    "Environment",
                    context.getEnvironmentConfig()
                            .getEnvironment());

            extent.setSystemInfo(
                    "Browser",
                    context.getBrowserConfig()
                            .getBrowser());

            extent.setSystemInfo(
                    "Execution Id",
                    context.getExecutionId());

            extent.setSystemInfo(
                    "Java Version",
                    System.getProperty(
                            "java.version"));

            extent.setSystemInfo(
                    "Operating System",
                    System.getProperty(
                            "os.name"));

            ReportManager
                    .getContext()
                    .setExtentReportPath(
                            reportFile.toString());
        }

        return extent;
    }

    public static ExtentTest startScenario(
            String featureName,
            String scenarioName) {

        ExtentReports reports =
                getInstance();

        ExtentTest feature =
                FEATURE_TEST.get();

        if (feature == null) {

            feature =
                    reports.createTest(
                            featureName);

            FEATURE_TEST.set(feature);
        }

        return feature.createNode(
                scenarioName);
    }

    public static void flush() {

        if (extent != null) {

            extent.flush();
        }

        FEATURE_TEST.remove();
    }
}