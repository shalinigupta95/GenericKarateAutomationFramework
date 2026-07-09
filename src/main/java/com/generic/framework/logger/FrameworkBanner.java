package com.generic.framework.logger;

public final class FrameworkBanner {

    private FrameworkBanner() {
    }

    public static void printBanner() {

        FrameworkLogger.info("*******************************************************");
        FrameworkLogger.info("* Generic Karate Automation Framework                 *");
        FrameworkLogger.info("* Version : 1.0                                       *");
        FrameworkLogger.info("* Java    : 17                                        *");
        FrameworkLogger.info("* Maven   : 3.9.x                                     *");
        FrameworkLogger.info("*******************************************************");

    }

}