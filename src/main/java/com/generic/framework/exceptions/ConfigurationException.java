package com.generic.framework.exceptions;

/**
 * Exception thrown when framework configuration is invalid.
 */
public class ConfigurationException extends FrameworkException {

    public ConfigurationException(String message) {
        super(message);
    }

    public ConfigurationException(String message,
                                  Throwable cause) {
        super(message, cause);
    }

}