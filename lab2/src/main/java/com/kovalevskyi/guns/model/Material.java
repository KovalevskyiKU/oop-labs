package com.kovalevskyi.guns.model;

import java.util.Locale;

/**
 * Material a gun is made of.
 */
public enum Material {
    STEEL,
    ALUMINIUM,
    POLYMER,
    TITANIUM,
    WOOD;

    public String getXmlValue() {
        return name().toLowerCase(Locale.ROOT);
    }

    /**
     * Finds constant by its XML value.
     *
     * @param value XML value
     * @return constant
     */
    public static Material fromXml(String value) {
        return XmlEnums.fromXml(values(), Material::getXmlValue, value);
    }
}
