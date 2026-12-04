package com.kovalevskyi.guns.parser;

/**
 * Thrown when guns XML cannot be parsed.
 */
public class GunParseException extends Exception {

    /**
     * Creates exception.
     *
     * @param message description
     * @param cause   original exception
     */
    public GunParseException(String message, Throwable cause) {
        super(message, cause);
    }
}
