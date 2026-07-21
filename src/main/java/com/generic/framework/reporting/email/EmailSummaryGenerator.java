package com.generic.framework.reporting.email;

import com.generic.framework.reporting.context.ExecutionSummary;
import com.generic.framework.reporting.context.ExecutionStatistics;
import com.generic.framework.reporting.utilities.FileUtils;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class EmailSummaryGenerator {

    private EmailSummaryGenerator() {
    }

    public static String generate(
            ExecutionSummary summary) {

        ExecutionStatistics statistics =
                summary.getStatistics();

        String html =
                EmailTemplate.generate(
                        summary,
                        statistics);

        Path path =
                Paths.get(
                        "reports",
                        "email",
                        "email-summary.html");

        FileUtils.write(
                path,
                html);

        return path.toString();
    }
}