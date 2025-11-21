package com.testsphere.core.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties file NOT found in resources!");
            }

            props.load(input);

            System.getProperties().forEach((k,v) -> props.setProperty(k.toString(), v.toString()));
        } catch (IOException ex) {
            throw new RuntimeException("Failed to load configurations: " + ex.getMessage());
        }
    }

    private ConfigManager() {}

    public static String get(ConfigKeys key) {
        return props.getProperty(key.getKey());
    }

    public static int getInt (ConfigKeys key) {
        return Integer.parseInt(props.getProperty(key.getKey()));
    }
}
