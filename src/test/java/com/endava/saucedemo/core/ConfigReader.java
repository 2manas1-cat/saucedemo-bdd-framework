package com.endava.saucedemo.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties was not found");
            }

            PROPERTIES.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read config.properties", exception);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String value = getOrDefault(key, null);

        if (value == null) {
            throw new IllegalArgumentException("Missing configuration value: " + key);
        }

        return value;
    }

    public static String getOrDefault(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }

        String fileValue = PROPERTIES.getProperty(key);
        if (fileValue != null && !fileValue.isBlank()) {
            return fileValue.trim();
        }

        return defaultValue;
    }
}
