package com.generic.framework.constants;

/**
 * Framework-wide constants.
 * Avoid hardcoding strings across the project.
 */
public final class FrameworkConstants {

    private FrameworkConstants() {
        throw new IllegalStateException("Utility class");
    }

    /*========================
      System Properties
     ========================*/

    public static final String ENV = "env";
    public static final String BROWSER = "browser";
    public static final String HEADLESS = "headless";
    public static final String THREADS = "threads";
    public static final String RETRY = "retry";
    public static final String TAGS = "tags";

    /*========================
      Default Values
     ========================*/

    public static final String DEFAULT_ENV = "local";
    public static final String DEFAULT_BROWSER = "chrome";
    public static final boolean DEFAULT_HEADLESS = false;
    public static final int DEFAULT_THREADS = 1;
    public static final int DEFAULT_RETRY = 2;

    /*========================
      Resource Locations
     ========================*/

    public static final String ENVIRONMENT_FOLDER = "environments/";

    public static final String CONFIG_FOLDER = "config/";

    public static final String FEATURE_FOLDER = "classpath:features/";

    /*========================
      Log Locations
     ========================*/

    public static final String REPORT_FOLDER = "reports/";
    public static final String LOG_FOLDER = "logs/";
    public static final String SCREENSHOT_FOLDER = "screenshots/";
    public static String getEnvironmentFile(String environment) {
        return ENVIRONMENT_FOLDER + environment + ".properties";
    }

}