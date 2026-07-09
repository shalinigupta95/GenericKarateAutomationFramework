package com.generic.framework.config;

/**
 * Browser Configuration
 */
public final class BrowserConfiguration {

    private BrowserConfiguration() {
    }

    public static String browser() {

        return ConfigurationManager.getBrowser();

    }

    public static boolean headless() {

        return ConfigurationManager.isHeadless();

    }

}