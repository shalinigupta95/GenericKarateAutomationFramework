package com.generic.framework.reporting.dashboard;

import com.generic.framework.reporting.context.ExecutionStatistics;
import com.generic.framework.reporting.context.ExecutionSummary;

public final class DashboardTemplate {

    private DashboardTemplate() {
    }

    public static String generate(
            ExecutionSummary summary) {

        ExecutionStatistics statistics =
                summary.getStatistics();

        return """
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

                <p><b>Execution ID:</b> %s</p>
                <p><b>Environment:</b> %s</p>
                <p><b>Browser:</b> %s</p>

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
                summary.getExecutionId(),
                summary.getEnvironment(),
                summary.getBrowser(),
                statistics.getTotalScenarios(),
                statistics.getPassedScenarios(),
                statistics.getFailedScenarios(),
                statistics.getSkippedScenarios(),
                statistics.getPassPercentage());
    }
}