package com.generic.framework.logger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Creates SLF4J logger instances.
 */
public final class LoggerManager {

    private LoggerManager() {
    }

    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    public static Logger getFrameworkLogger() {
        return LoggerFactory.getLogger("FrameworkLogger");
    }
}