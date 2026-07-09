package com.generic.framework.logger;

import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public final class LogCleanupManager {

    private static final int RETENTION_DAYS = 30;

    private LogCleanupManager() {
    }

    public static void cleanupLogs() {

        Path logFolder = Paths.get("logs");

        if (!Files.exists(logFolder)) {
            return;
        }

        try {

            Files.walk(logFolder)
                    .filter(Files::isRegularFile)
                    .forEach(LogCleanupManager::deleteOldLog);

        } catch (IOException ignored) {
        }

    }

    private static void deleteOldLog(Path path) {

        try {

            Instant modified =
                    Files.getLastModifiedTime(path).toInstant();

            if (modified.isBefore(
                    Instant.now().minus(
                            RETENTION_DAYS,
                            ChronoUnit.DAYS))) {

                Files.delete(path);

            }

        } catch (IOException ignored) {
        }

    }

}