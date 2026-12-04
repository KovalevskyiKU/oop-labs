package com.kovalevskyi.guns.parser;

import java.util.Optional;

/**
 * Element and attribute names used in guns.xml.
 */
public enum GunXmlTag {
    GUNS("guns"),
    GUN("gun"),
    ID("id"),
    HANDY("handy"),
    MODEL("model"),
    ORIGIN("origin"),
    TTC("ttc"),
    FIRING_RANGE("firing-range"),
    SIGHTING_RANGE("sighting-range"),
    CLIP("clip"),
    OPTICS("optics"),
    MATERIAL("material");

    private final String value;

    GunXmlTag(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    /**
     * Finds tag by its name.
     *
     * @param name element or attribute name
     * @return tag, or empty if the name is unknown
     */
    public static Optional<GunXmlTag> fromValue(String name) {
        for (GunXmlTag tag : values()) {
            if (tag.value.equals(name)) {
                return Optional.of(tag);
            }
        }
        return Optional.empty();
    }
}
