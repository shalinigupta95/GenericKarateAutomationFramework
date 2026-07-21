package com.generic.framework.reporting.utilities;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileUtils {

    private FileUtils() {
    }

    public static void write(
            Path path,
            String content) {

        try {

            Files.createDirectories(
                    path.getParent());

            Files.writeString(
                    path,
                    content,
                    StandardCharsets.UTF_8);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to write file: " + path,
                    e);
        }
    }
}