package com.kovalevskyi.gems.config;

import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppConfigTest {

    @Test
    void loadsAllParametersFromResource() {
        AppConfig config = AppConfig.fromResource("test-necklace.properties");
        assertEquals("test-gems.csv", config.getGemsFile());
        assertEquals("Test necklace", config.getNecklaceName());
        assertEquals(20000, config.getBudget());
        assertEquals(3, config.getMaxStones());
        assertEquals(60, config.getMinTransparency());
        assertEquals(100, config.getMaxTransparency());
    }

    @Test
    void failsWhenResourceIsMissing() {
        assertThrows(IllegalStateException.class, () -> AppConfig.fromResource("missing.properties"));
    }

    @Test
    void failsWhenPropertyIsMissingOrBlank() {
        Properties properties = new Properties();
        properties.setProperty("gems.file", "gems.csv");
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> new AppConfig(properties));
        assertEquals("Missing config property: necklace.name", e.getMessage());

        properties.setProperty("necklace.name", "  ");
        assertThrows(IllegalStateException.class, () -> new AppConfig(properties));
    }
}
