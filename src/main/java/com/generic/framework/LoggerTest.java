package com.generic.framework;

import com.generic.framework.core.FrameworkInitializer;
import com.generic.framework.logger.FrameworkLogger;

public class LoggerTest {

    public static void main(String[] args) {

        System.setProperty("env", "qa");

        System.setProperty("browser", "chrome");

        FrameworkInitializer.initialize();

        FrameworkLogger.info("Framework Started");

        FrameworkLogger.debug("Debug Message");

        FrameworkLogger.warn("Warning Message");

        FrameworkLogger.error("Error Message");

        System.out.println("Finished");

    }

}