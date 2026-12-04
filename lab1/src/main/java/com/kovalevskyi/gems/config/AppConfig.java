package com.kovalevskyi.gems.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Initialization parameters of the application loaded from a properties file.
 */
public class AppConfig {

    private final String gemsFile;
    private final String necklaceName;
    private final double budget;
    private final int maxStones;
    private final int minTransparency;
    private final int maxTransparency;

    /**
     * Creates configuration from properties.
     *
     * @param properties source properties
     */
    public AppConfig(Properties properties) {
        this.gemsFile = required(properties, "gems.file");
        this.necklaceName = required(properties, "necklace.name");
        this.budget = Double.parseDouble(required(properties, "necklace.budget"));
        this.maxStones = Integer.parseInt(required(properties, "necklace.maxStones"));
        this.minTransparency = Integer.parseInt(required(properties, "search.transparency.min"));
        this.maxTransparency = Integer.parseInt(required(properties, "search.transparency.max"));
    }

    /**
     * Loads configuration from a classpath resource.
     *
     * @param resourceName name of the resource
     * @return configuration
     */
    public static AppConfig fromResource(String resourceName) {
        try (InputStream in = AppConfig.class.getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IllegalStateException("Config not found: " + resourceName);
            }
            Properties properties = new Properties();
            properties.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            return new AppConfig(properties);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String required(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing config property: " + key);
        }
        return value.trim();
    }

    public String getGemsFile() {
        return gemsFile;
    }

    public String getNecklaceName() {
        return necklaceName;
    }

    public double getBudget() {
        return budget;
    }

    public int getMaxStones() {
        return maxStones;
    }

    public int getMinTransparency() {
        return minTransparency;
    }

    public int getMaxTransparency() {
        return maxTransparency;
    }
}
