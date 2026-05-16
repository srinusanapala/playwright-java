package com.orangehrm.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class FrameworkConfig {
    private static final String DEFAULT_CONFIG = "config/config.properties";
    private static final Properties PROPERTIES = loadProperties();

    private FrameworkConfig() {
    }

    public static String get(String key) {
        return System.getProperty(key, PROPERTIES.getProperty(key));
    }

    public static String get(String key, String defaultValue) {
        return System.getProperty(key, PROPERTIES.getProperty(key, defaultValue));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    private static Properties loadProperties() {
        String configPath = System.getProperty("config", DEFAULT_CONFIG);
        Properties properties = new Properties();
        try (InputStream stream = FrameworkConfig.class.getClassLoader().getResourceAsStream(configPath)) {
            if (stream == null) {
                throw new IllegalStateException("Configuration file not found on classpath: " + configPath);
            }
            properties.load(stream);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load configuration: " + configPath, e);
        }
    }
}
