package com.kovalevskyi.guns.model;

/**
 * Whether a gun is held with one or two hands.
 */
public enum Handy {
    ONE_HANDED("one-handed"),
    TWO_HANDED("two-handed");

    private final String xmlValue;

    Handy(String xmlValue) {
        this.xmlValue = xmlValue;
    }

    public String getXmlValue() {
        return xmlValue;
    }

    /**
     * Finds constant by its XML value.
     *
     * @param value XML value
     * @return constant
     */
    public static Handy fromXml(String value) {
        return XmlEnums.fromXml(values(), Handy::getXmlValue, value);
    }
}
