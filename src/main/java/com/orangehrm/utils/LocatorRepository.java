package com.orangehrm.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public final class LocatorRepository {
    private static final Map<String, Properties> CACHE = new ConcurrentHashMap<>();

    private LocatorRepository() {
    }

    public static String get(String page, String key) {
        Properties locators = CACHE.computeIfAbsent(page, LocatorRepository::load);
        String value = locators.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Locator not found: " + page + "." + key);
        }
        return value;
    }

    private static Properties load(String page) {
        String path = "locators/" + page + ".properties";
        Properties properties = new Properties();
        try (InputStream stream = LocatorRepository.class.getClassLoader().getResourceAsStream(path)) {
            if (stream == null) {
                throw new IllegalStateException("Locator file not found: " + path);
            }
            properties.load(stream);
            return properties;
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load locator file: " + path, e);
        }
    }
}
