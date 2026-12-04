package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.Gun;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Parser of guns.xml into a list of {@link Gun} objects.
 */
public interface GunParser {

    /**
     * Parses guns from a stream.
     *
     * @param input XML data
     * @return parsed guns in document order
     * @throws GunParseException if the document cannot be parsed
     */
    List<Gun> parse(InputStream input) throws GunParseException;

    /**
     * Parses guns from a file.
     *
     * @param file XML file
     * @return parsed guns in document order
     * @throws GunParseException if the file cannot be read or parsed
     */
    default List<Gun> parse(Path file) throws GunParseException {
        try (InputStream input = Files.newInputStream(file)) {
            return parse(input);
        } catch (IOException e) {
            throw new GunParseException("Cannot read " + file, e);
        }
    }
}
