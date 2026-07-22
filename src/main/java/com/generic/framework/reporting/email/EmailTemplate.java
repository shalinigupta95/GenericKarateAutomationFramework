package com.generic.framework.reporting.email;

import com.generic.framework.reporting.context.ExecutionStatistics;
import com.generic.framework.reporting.context.ExecutionSummary;

public final class EmailTemplate {

    private EmailTemplate() {
    }

    public static String generate(
            ExecutionSummary summary,
            ExecutionStatistics statistics) {

        return """
                <html>
                <body>

                <h2>Automation Execution Summary</h2>

                <table border="1"
                       cellpadding="8"
                       cellspacing="0">

                    <tr>
                        <td><b>Execution ID</b></td>
                        <td>%s</td>
                    </tr>

                    <tr>
                        <td><b>Environment</b></td>
                        <td>%s</td>
                    </tr>

                    <tr>
                        <td><b>Browser</b></td>
                        <td>%s</td>
                    </tr>

                    <tr>
                        <td><b>Total Scenarios</b></td>
                        <td>%d</td>
                    </tr>

                    <tr>
                        <td><b>Passed</b></td>
                        <td>%d</td>
                    </tr>

                    <tr>
                        <td><b>Failed</b></td>
                        <td>%d</td>
                    </tr>

                    <tr>
                        <td><b>Skipped</b></td>
                        <td>%d</td>
                    </tr>

                    <tr>
                        <td><b>Pass Percentage</b></td>
                        <td>%.2f%%</td>
                    </tr>

                </table>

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