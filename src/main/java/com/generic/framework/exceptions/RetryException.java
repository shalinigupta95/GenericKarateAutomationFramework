package com.generic.framework.exceptions;

public class RetryException extends FrameworkException {

    public RetryException(String message) {
        super(message);
    }

    public RetryException(String message,
                          Throwable cause) {
        super(message, cause);
    }

}