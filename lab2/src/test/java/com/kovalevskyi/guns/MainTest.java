package com.kovalevskyi.guns;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @TempDir
    Path tempDir;

    @Test
    void runReturnsGunsSortedByModelAndWritesGroupedDocument() throws Exception {
        Path output = tempDir.resolve("out/grouped.xml");

        assertEquals(List.of(TestData.AK, TestData.BARRETT, TestData.COLT, TestData.FORT_12,
                TestData.FORT_221, TestData.GLOCK),
                Main.run(TestData.url("guns.xml"), TestData.url("guns.xsd"),
                        TestData.url("guns-by-handy.xsl"), output));
        String grouped = Files.readString(output);
        assertTrue(grouped.contains("<one-handed>"));
        assertTrue(grouped.contains("<two-handed>"));
    }

    @Test
    void runRejectsInvalidDocument() {
        assertThrows(IllegalStateException.class, () -> Main.run(TestData.url("invalid-guns.xml"),
                TestData.url("guns.xsd"), TestData.url("guns-by-handy.xsl"), tempDir.resolve("x.xml")));
    }

    @Test
    void mainWritesOutputToGivenPath() throws Exception {
        Path output = tempDir.resolve("main.xml");
        Main.main(new String[] {output.toString()});
        assertTrue(Files.exists(output));
    }
}
