package com.kovalevskyi.guns.model;

import java.util.function.Function;

/**
 * Shared lookup of enum constants by their XML representation.
 */
final class XmlEnums {

    private XmlEnums() {
    }

    static <E extends Enum<E>> E fromXml(E[] constants, Function<E, String> xmlValue, String value) {
        for (E constant : constants) {
            if (xmlValue.apply(constant).equals(value)) {
                return constant;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
