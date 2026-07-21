package com.generic.framework.reporting.manager;

import com.generic.framework.reporting.context.ExecutionModel;
import com.generic.framework.reporting.utilities.JsonUtils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class HistoryManager {

    private HistoryManager() {
    }

    public static void save() {

        ExecutionModel executionModel =
                ReportManager.getExecutionModel();

        if (executionModel == null) {
            throw new IllegalStateException(
                    "Execution model is not initialized");
        }

        String executionId =
                executionModel.getExecutionId();

        Path historyDirectory =
                Paths.get(
                        "reports",
                        "history");

        try {

            Files.createDirectories(
                    historyDirectory);

            Path historyFile =
                    historyDirectory.resolve(
                            executionId + ".json");

            JsonUtils.write(
                    historyFile,
                    executionModel);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to save execution history",
                    e);
        }
    }
}