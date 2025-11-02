package com.example.api.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Properties;

public final class ConfigManager {
    private static final String DEFAULT_ENV = "dev";
    private static final Properties PROPS = new Properties();

    static {
        String env = System.getProperty("env", System.getenv().getOrDefault("env", DEFAULT_ENV));
        String fileName = String.format("config-%s.properties", env);
        try (InputStream in = ConfigManager.class.getClassLoader().getResourceAsStream(fileName)) {
            if (Objects.isNull(in)) {
                throw new IllegalStateException("Could not find properties file: " + fileName);
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties for environment", e);
        }
    }

    private ConfigManager() {}

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static int getTimeoutSeconds() {
        return Integer.parseInt(get("timeout.seconds"));
    }

    public static String getAuthToken() {
        return getOptional("auth.token");
    }

    public static String getDatabaseUrl() { return get("db.url"); }

    public static String getDatabaseUser() { return get("db.user"); }

    public static String getDatabasePassword() { return get("db.password"); }

    public static String get(String key) {
        String value = PROPS.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing config key: " + key);
        }
        return value;
    }

    public static String getOptional(String key) {
        return PROPS.getProperty(key, "");
    }
}


