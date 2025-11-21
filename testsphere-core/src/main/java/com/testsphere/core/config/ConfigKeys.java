package com.testsphere.core.config;

public enum ConfigKeys {
    BASE_URL("base.url"),
    BROWSER("browser"),
    TIMEOUT("timeout"),
    ENV("environment");

    private final String key;

    ConfigKeys (String key) {
        this.key = key;
    }

    public String getKey () {
        return key;
    }
}
