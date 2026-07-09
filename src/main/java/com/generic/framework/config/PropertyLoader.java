package com.generic.framework.config;

import com.generic.framework.exceptions.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class PropertyLoader {

    private static final ConcurrentMap<String, Properties> CACHE =
            new ConcurrentHashMap<>();

    private PropertyLoader() {
    }

    public static Properties load(String fileName) {

        return CACHE.computeIfAbsent(fileName, PropertyLoader::read);

    }

    private static Properties read(String fileName) {

        try (InputStream inputStream =
                     PropertyLoader.class.getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (inputStream == null) {

                throw new ConfigurationException(
                        "Unable to locate property file : " + fileName);

            }

            Properties properties = new Properties();

            properties.load(inputStream);

            return properties;

        } catch (IOException e) {

            throw new ConfigurationException(
                    "Unable to load property file : " + fileName,
                    e);

        }

    }

}