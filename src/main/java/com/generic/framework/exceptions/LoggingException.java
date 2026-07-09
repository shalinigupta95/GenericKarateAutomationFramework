package com.generic.framework.exceptions;

public class LoggingException extends FrameworkException {

    public LoggingException(String message) {
        super(message);
    }

    public LoggingException(String message,
                            Throwable cause) {
        super(message, cause);
    }

}