package com.generic.framework.reporting.configuration;

/**
 * Reporting configuration.
 */
public final class ReportConfiguration {

    private ReportConfiguration() {
        throw new IllegalStateException("Utility class");
    }

    public static final String REPORT_NAME =
            "Generic Karate Automation Report";

    public static final String DOCUMENT_TITLE =
            "Karate Automation Execution Report";

    public static final String FRAMEWORK_NAME =
            "Generic Karate Automation Framework";

    public static final String FRAMEWORK_VERSION =
            "1.0.0";

    public static final String COMPANY_NAME =
            "Automation Framework";
}