package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.TestData;
import com.kovalevskyi.guns.parser.GunParserFactory.ParserType;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.io.InputStream;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GunParserTest {

    @TempDir
    Path tempDir;

    @ParameterizedTest
    @EnumSource(ParserType.class)
    void parsesAllGunsInDocumentOrder(ParserType type) throws Exception {
        try (InputStream input = TestData.stream("guns.xml")) {
            assertEquals(TestData.ALL, GunParserFactory.create(type).parse(input));
        }
    }

    @ParameterizedTest
    @EnumSource(ParserType.class)
    void parsesFile(ParserType type) throws Exception {
        Path file = Paths.get(TestData.url("guns.xml").toURI());
        assertEquals(TestData.ALL, GunParserFactory.create(type).parse(file));
    }

    @ParameterizedTest
    @EnumSource(ParserType.class)
    void failsOnMissingFile(ParserType type) {
        GunParser parser = GunParserFactory.create(type);
        assertThrows(GunParseException.class, () -> parser.parse(tempDir.resolve("missing.xml")));
    }

    @ParameterizedTest
    @EnumSource(ParserType.class)
    void failsOnMalformedDocument(ParserType type) throws Exception {
        GunParser parser = GunParserFactory.create(type);
        Path file = resourcePath("malformed-guns.xml");
        assertThrows(GunParseException.class, () -> parser.parse(file));
    }

    @ParameterizedTest
    @EnumSource(ParserType.class)
    void failsOnUnknownEnumValue(ParserType type) throws Exception {
        GunParser parser = GunParserFactory.create(type);
        Path file = resourcePath("bad-value-guns.xml");
        GunParseException e = assertThrows(GunParseException.class, () -> parser.parse(file));
        assertEquals("Invalid gun data", e.getMessage());
    }

    private static Path resourcePath(String name) throws URISyntaxException {
        return Paths.get(TestData.url(name).toURI());
    }
}
