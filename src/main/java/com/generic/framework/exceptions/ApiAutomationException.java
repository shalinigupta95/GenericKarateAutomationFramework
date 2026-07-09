package com.generic.framework.exceptions;

public class ApiAutomationException extends FrameworkException {

    public ApiAutomationException(String message) {
        super(message);
    }

    public ApiAutomationException(String message,
                                  Throwable cause) {
        super(message, cause);
    }

}