function fn() {

    var FrameworkInitializer = Java.type(
        'com.generic.framework.core.FrameworkInitializer'
    );

    FrameworkInitializer.initialize();

    var KarateConfigBridge = Java.type(
        'com.generic.framework.bridge.KarateConfigBridge'
    );

    var bridge = new KarateConfigBridge();

    var config = bridge.getConfiguration();

    karate.log("====================================");
    karate.log("Environment :", config.environment);
    karate.log("Browser     :", config.browser);
    karate.log("====================================");

    karate.configure('connectTimeout', config.connectionTimeout);
    karate.configure('readTimeout', config.readTimeout);

    return config;

}