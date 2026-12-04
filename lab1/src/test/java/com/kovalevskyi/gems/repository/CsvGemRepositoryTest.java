package com.kovalevskyi.gems.repository;

import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.model.GemColor;
import com.kovalevskyi.gems.model.PreciousGem;
import com.kovalevskyi.gems.model.SemiPreciousGem;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CsvGemRepositoryTest {

    private static CsvGemRepository fromText(String text) {
        return new CsvGemRepository(() -> new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void parsesGemsSkippingCommentsAndEmptyLines() {
        List<Gem> gems = fromText("# header\n\nPRECIOUS;Ruby;2.0;3000;70;RED\n"
                + " semi_precious ; Topaz ; 2.5 ; 200 ; 90 ; yellow \n").findAll();
        assertEquals(List.of(new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED),
                new SemiPreciousGem("Topaz", 2.5, 200, 90, GemColor.YELLOW)), gems);
    }

    @Test
    void readsClasspathResource() {
        List<Gem> gems = CsvGemRepository.fromResource("test-gems.csv").findAll();
        assertEquals(2, gems.size());
        assertInstanceOf(PreciousGem.class, gems.get(0));
        assertInstanceOf(SemiPreciousGem.class, gems.get(1));
    }

    @Test
    void failsOnMissingResource() {
        GemDataException e = assertThrows(GemDataException.class,
                () -> CsvGemRepository.fromResource("missing.csv").findAll());
        assertInstanceOf(IOException.class, e.getCause());
    }

    @Test
    void failsOnWrongFieldCount() {
        assertThrows(GemDataException.class, () -> fromText("PRECIOUS;Ruby;2.0").findAll());
    }

    @Test
    void failsOnUnknownType() {
        GemDataException e = assertThrows(GemDataException.class,
                () -> fromText("ORGANIC;Pearl;1;100;50;COLORLESS").findAll());
        assertEquals("Line 1: unknown gem type ORGANIC", e.getMessage());
    }

    @Test
    void failsOnInvalidNumberOrColor() {
        assertThrows(GemDataException.class, () -> fromText("PRECIOUS;Ruby;abc;3000;70;RED").findAll());
        assertThrows(GemDataException.class, () -> fromText("PRECIOUS;Ruby;2;3000;70;PINK").findAll());
        assertThrows(GemDataException.class, () -> fromText("PRECIOUS;Ruby;2;3000;170;RED").findAll());
    }

    @Test
    void wrapsReadErrors() {
        CsvGemRepository repository = new CsvGemRepository(() -> {
            throw new IOException("disk error");
        });
        GemDataException e = assertThrows(GemDataException.class, repository::findAll);
        assertEquals("disk error", e.getCause().getMessage());
    }
}
