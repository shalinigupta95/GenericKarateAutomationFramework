package com.generic.framework.reporting.dashboard;

import com.generic.framework.reporting.context.ExecutionSummary;
import com.generic.framework.reporting.utilities.FileUtils;

import java.nio.file.Path;
import java.nio.file.Paths;

public final class DashboardGenerator {

    private DashboardGenerator() {
    }

    public static String generate(
            ExecutionSummary summary) {

        String html =
                DashboardTemplate.generate(
                        summary);

        Path path =
                Paths.get(
                        "reports",
                        "dashboard",
                        "dashboard.html");

        FileUtils.write(
                path,
                html);

        return path.toString();
    }
}