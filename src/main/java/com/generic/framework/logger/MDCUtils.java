package com.generic.framework.logger;

import org.slf4j.MDC;

public final class MDCUtils {

    private MDCUtils() {
    }

    public static void initialize(String environment,
                                  String browser,
                                  String executionId) {

        MDC.put("environment", environment);
        MDC.put("browser", browser);
        MDC.put("executionId", executionId);
    }

    public static void clear() {
        MDC.clear();
    }
}