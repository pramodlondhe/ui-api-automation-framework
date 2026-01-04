package com.fact.config;

import java.io.InputStream;
import java.util.Properties;

/**
 * Loads environment-specific configuration based on the provided profile.
 * Injectable by PicoContainer.
 */
public class ConfigLoader {

    private final Properties props = new Properties();

    /**
     * Constructor called by PicoContainer automatically.
     * Pass the profile as constructor argument.
     *
     */
    public ConfigLoader() {
        String profile = System.getProperty("env", "dev"); // default to dev
        String fileName = String.format("env-%s.properties", profile);

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("Properties file not found: " + fileName);
            }
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load properties for profile: " + profile, e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }

    public int getInt(String key) {
        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return Integer.parseInt(value);
    }

    public boolean getBoolean(String key) {
        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return Boolean.parseBoolean(value);
    }
}