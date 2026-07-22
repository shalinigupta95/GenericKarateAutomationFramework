package com.generic.framework.reporting.constants;

/**
 * Reporting constants.
 */
public final class ReportConstants {

    private ReportConstants() {
        throw new IllegalStateException("Utility class");
    }

    /*
     * Root reporting directory
     */
    public static final String REPORT_ROOT = "reports";

    /*
     * Report folders
     */
    public static final String EXTENT_FOLDER = "extent";

    public static final String KARATE_FOLDER = "karate";

    public static final String DASHBOARD_FOLDER = "dashboard";

    public static final String HISTORY_FOLDER = "history";

    /*
     * Report files
     */
    public static final String EXTENT_REPORT =
            "extent-report.html";

    public static final String DASHBOARD_REPORT =
            "index.html";

    public static final String EXECUTION_SUMMARY =
            "execution-summary.json";

    /*
     * Karate report
     */
    public static final String KARATE_REPORT =
            "karate-summary.html";

    /*
     * Date-time format
     */
    public static final String EXECUTION_FOLDER_FORMAT =
            "yyyy-MM-dd_HH-mm-ss";
}