package com.generic.framework.runner;

import com.generic.framework.lifecycle.FrameworkLifecycleManager;
//import io.karatelabs.junit5.Karate;
import com.intuit.karate.junit5.Karate;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public class TestRunner {

    @BeforeAll
    public static void beforeAll() {

        FrameworkLifecycleManager.beforeSuite();
    }

    @AfterAll
    public static void afterAll() {

        FrameworkLifecycleManager.afterSuite();
    }

    @Karate.Test
    public Karate runTests() {

        return Karate.run(
                "classpath:features"
        );
    }
}