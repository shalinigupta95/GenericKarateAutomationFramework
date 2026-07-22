package com.generic.framework.reporting.utilities;

import com.generic.framework.reporting.constants.ReportConstants;
import com.generic.framework.reporting.context.ExecutionModel;
import com.generic.framework.reporting.context.ExecutionStatistics;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ReportUtils {

    private ReportUtils() {
    }

    public static String generateDashboard(
            ExecutionModel model) {

        ExecutionStatistics statistics =
                model.getStatistics();

        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>Automation Dashboard</title>
                    <style>
                        body {
                            font-family: Arial;
                            margin: 30px;
                        }

                        .card {
                            display: inline-block;
                            padding: 20px;
                            margin: 10px;
                            border: 1px solid #ddd;
                            border-radius: 8px;
                            min-width: 150px;
                        }
                    </style>
                </head>

                <body>

                <h1>Automation Execution Dashboard</h1>

                <p>
                <b>Execution ID:</b>
                %s
                </p>

                <p>
                <b>Environment:</b>
                %s
                </p>

                <p>
                <b>Browser:</b>
                %s
                </p>

                <div class="card">
                    <h3>Total Scenarios</h3>
                    <h2>%d</h2>
                </div>

                <div class="card">
                    <h3>Passed</h3>
                    <h2>%d</h2>
                </div>

                <div class="card">
                    <h3>Failed</h3>
                    <h2>%d</h2>
                </div>

                <div class="card">
                    <h3>Skipped</h3>
                    <h2>%d</h2>
                </div>

                <div class="card">
                    <h3>Pass Percentage</h3>
                    <h2>%.2f%%</h2>
                </div>

                </body>
                </html>
                """.formatted(
                model.getExecutionId(),
                model.getEnvironment(),
                model.getBrowser(),
                statistics.getTotalScenarios(),
                statistics.getPassedScenarios(),
                statistics.getFailedScenarios(),
                statistics.getSkippedScenarios(),
                statistics.getPassPercentage());

        Path dashboardDirectory =
                Paths.get(
                        ReportConstants.REPORT_ROOT,
                        ReportConstants.DASHBOARD_FOLDER);

        Path dashboard =
                dashboardDirectory.resolve(
                        ReportConstants.DASHBOARD_REPORT);

        try {

            Files.createDirectories(
                    dashboardDirectory);

            Files.writeString(
                    dashboard,
                    html,
                    StandardCharsets.UTF_8);

            return dashboard.toString();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to generate dashboard",
                    e);
        }
    }
}