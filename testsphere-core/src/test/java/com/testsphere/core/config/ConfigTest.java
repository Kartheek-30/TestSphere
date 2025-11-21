package com.testsphere.core.config;


import org.testng.annotations.Test;

public class ConfigTest {

    @Test
    public void verifyConfigValues () {
        System.out.println("Browser: " + ConfigManager.get(ConfigKeys.BROWSER));
        System.out.println("Base URL: " + ConfigManager.get(ConfigKeys.BASE_URL));
        System.out.println("Timeout: " + ConfigManager.getInt(ConfigKeys.TIMEOUT));
    }
}
