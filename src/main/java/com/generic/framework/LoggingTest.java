package com.generic.framework;

import com.generic.framework.enums.ScenarioStatus;
import com.generic.framework.lifecycle.FrameworkLifecycleManager;
import com.generic.framework.logger.FrameworkLogger;
import org.junit.jupiter.api.Test;

public class LoggingTest {

    @Test
    void verifyLogging() {

        System.setProperty("env", "qa");
        System.setProperty("browser", "chrome");

        FrameworkLifecycleManager.beforeSuite();

        FrameworkLifecycleManager.beforeScenario(
                "Logging.feature",
                "Verify Logging");

        FrameworkLogger.info("Framework Started");
        FrameworkLogger.debug("Debug Message");
        FrameworkLogger.warn("Warning Message");
        FrameworkLogger.error("Error Message");

        FrameworkLifecycleManager.afterScenario(
                ScenarioStatus.PASSED);

        FrameworkLifecycleManager.afterSuite();
    }
}