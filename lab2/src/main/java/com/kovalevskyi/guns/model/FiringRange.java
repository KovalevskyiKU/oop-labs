package com.kovalevskyi.guns.model;

/**
 * Firing range category.
 */
public enum FiringRange {
    /** 0-500 meters. */
    CLOSE("close", 0, 500),
    /** 500-1000 meters. */
    MEDIUM("medium", 500, 1000),
    /** 1000 meters and more. */
    FAR("far", 1000, Integer.MAX_VALUE);

    private final String xmlValue;
    private final int minMeters;
    private final int maxMeters;

    FiringRange(String xmlValue, int minMeters, int maxMeters) {
        this.xmlValue = xmlValue;
        this.minMeters = minMeters;
        this.maxMeters = maxMeters;
    }

    public String getXmlValue() {
        return xmlValue;
    }

    public int getMinMeters() {
        return minMeters;
    }

    public int getMaxMeters() {
        return maxMeters;
    }

    /**
     * Finds constant by its XML value.
     *
     * @param value XML value
     * @return constant
     */
    public static FiringRange fromXml(String value) {
        return XmlEnums.fromXml(values(), FiringRange::getXmlValue, value);
    }
}
