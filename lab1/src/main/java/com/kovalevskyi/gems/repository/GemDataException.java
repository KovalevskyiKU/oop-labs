package com.kovalevskyi.gems.repository;

/**
 * Thrown when gems data cannot be read or is malformed.
 */
public class GemDataException extends RuntimeException {

    /**
     * Creates exception with a message.
     *
     * @param message description
     */
    public GemDataException(String message) {
        super(message);
    }

    /**
     * Creates exception with a message and a cause.
     *
     * @param message description
     * @param cause   original exception
     */
    public GemDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
