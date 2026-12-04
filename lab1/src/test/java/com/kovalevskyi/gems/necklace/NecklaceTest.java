package com.kovalevskyi.gems.necklace;

import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.model.GemColor;
import com.kovalevskyi.gems.model.PreciousGem;
import com.kovalevskyi.gems.model.SemiPreciousGem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NecklaceTest {

    private static final double DELTA = 1e-9;

    private final Gem topaz = new SemiPreciousGem("Topaz", 2.5, 200, 90, GemColor.YELLOW);
    private final Gem ruby = new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED);
    private final Gem onyx = new SemiPreciousGem("Onyx", 4.0, 50, 5, GemColor.BLACK);
    private Necklace necklace;

    @BeforeEach
    void setUp() {
        necklace = new Necklace("Test");
        necklace.addGem(topaz);
        necklace.addGem(ruby);
        necklace.addGem(onyx);
    }

    @Test
    void keepsNameAndGemsInAddingOrder() {
        assertEquals("Test", necklace.getName());
        assertEquals(List.of(topaz, ruby, onyx), necklace.getGems());
    }

    @Test
    void calculatesTotalWeightAndValue() {
        assertEquals(8.5, necklace.getTotalWeight(), DELTA);
        assertEquals(500 + 10200 + 200, necklace.getTotalValue(), DELTA);
    }

    @Test
    void emptyNecklaceHasZeroTotals() {
        Necklace empty = new Necklace("Empty");
        assertEquals(0, empty.getTotalWeight(), DELTA);
        assertEquals(0, empty.getTotalValue(), DELTA);
        assertTrue(empty.getGems().isEmpty());
    }

    @Test
    void sortsGemsByValueDescending() {
        necklace.sortByValue();
        assertEquals(List.of(ruby, topaz, onyx), necklace.getGems());
    }

    @Test
    void findsGemsByTransparencyRangeInclusive() {
        assertEquals(List.of(topaz, ruby), necklace.findByTransparency(70, 90));
        assertEquals(List.of(onyx), necklace.findByTransparency(0, 5));
        assertTrue(necklace.findByTransparency(91, 100).isEmpty());
    }

    @Test
    void rejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> necklace.findByTransparency(50, 10));
        assertThrows(NullPointerException.class, () -> necklace.addGem(null));
        assertThrows(NullPointerException.class, () -> new Necklace(null));
        assertThrows(UnsupportedOperationException.class, () -> necklace.getGems().clear());
    }
}
