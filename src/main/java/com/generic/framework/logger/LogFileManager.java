package com.generic.framework.logger;

import com.generic.framework.core.FrameworkContext;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class LogFileManager {

    private LogFileManager() {
    }

    public static synchronized String createExecutionLogFile() {

        FrameworkContext context = FrameworkContext.getInstance();

        if (context.getExecutionLogFile() != null) {
            return context.getExecutionLogFile();
        }

        String dateFolder = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        Path folder = Paths.get("logs", dateFolder);

        try {

            Files.createDirectories(folder);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        String env =
                context.getEnvironmentConfig().getEnvironment();

        String browser =
                context.getBrowserConfig().getBrowser();

        String timestamp =
                LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        String fileName =
                env + "_" +
                        browser + "_" +
                        timestamp + ".log";

        String fullPath =
                folder.resolve(fileName).toString();

        context.setExecutionLogFile(fullPath);

        System.setProperty("LOG_FILE", fullPath);

        return fullPath;

    }

}