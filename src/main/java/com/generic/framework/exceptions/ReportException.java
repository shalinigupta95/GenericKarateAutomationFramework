package com.generic.framework.exceptions;

public class ReportException extends FrameworkException {

    public ReportException(String message) {
        super(message);
    }

    public ReportException(String message,
                           Throwable cause) {
        super(message, cause);
    }

}