package com.generic.framework.exceptions;

public class EmailException extends FrameworkException {

    public EmailException(String message) {
        super(message);
    }

    public EmailException(String message,
                          Throwable cause) {
        super(message, cause);
    }

}