package com.generic.framework.reporting.utilities;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.nio.file.Files;
import java.nio.file.Path;

public final class JsonUtils {

    private static final ObjectMapper MAPPER =
            new ObjectMapper()
                    .findAndRegisterModules()
                    .enable(
                            SerializationFeature.INDENT_OUTPUT);

    private JsonUtils() {
    }

    public static void write(
            Path path,
            Object object) {

        try {

            Files.createDirectories(
                    path.getParent());

            MAPPER.writeValue(
                    path.toFile(),
                    object);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to write JSON file",
                    e);
        }
    }

    public static <T> T read(
            Path path,
            Class<T> type) {

        try {

            return MAPPER.readValue(
                    path.toFile(),
                    type);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to read JSON file",
                    e);
        }
    }
}