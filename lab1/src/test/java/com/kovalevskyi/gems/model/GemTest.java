package com.kovalevskyi.gems.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GemTest {

    private static final double DELTA = 1e-9;

    @Test
    void preciousGemValueGrowsWithTransparency() {
        Gem diamond = new PreciousGem("Diamond", 1.2, 5000, 95, GemColor.COLORLESS);
        assertEquals(1.2 * 5000 * 1.95, diamond.calculateValue(), DELTA);
        assertTrue(diamond.isPrecious());
    }

    @Test
    void semiPreciousGemValueDependsOnWeightAndPrice() {
        Gem topaz = new SemiPreciousGem("Topaz", 2.5, 200, 90, GemColor.YELLOW);
        assertEquals(500, topaz.calculateValue(), DELTA);
        assertFalse(topaz.isPrecious());
    }

    @Test
    void gettersReturnConstructorValues() {
        Gem ruby = new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED);
        assertEquals("Ruby", ruby.getName());
        assertEquals(2.0, ruby.getWeightCarats(), DELTA);
        assertEquals(3000, ruby.getPricePerCarat(), DELTA);
        assertEquals(70, ruby.getTransparency());
        assertEquals(GemColor.RED, ruby.getColor());
    }

    @Test
    void constructorRejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class,
                () -> new PreciousGem(null, 1, 1, 50, GemColor.RED));
        assertThrows(IllegalArgumentException.class,
                () -> new PreciousGem(" ", 1, 1, 50, GemColor.RED));
        assertThrows(IllegalArgumentException.class,
                () -> new PreciousGem("Ruby", 0, 1, 50, GemColor.RED));
        assertThrows(IllegalArgumentException.class,
                () -> new PreciousGem("Ruby", 1, -1, 50, GemColor.RED));
        assertThrows(IllegalArgumentException.class,
                () -> new SemiPreciousGem("Opal", 1, 1, -1, GemColor.BLUE));
        assertThrows(IllegalArgumentException.class,
                () -> new SemiPreciousGem("Opal", 1, 1, 101, GemColor.BLUE));
        assertThrows(NullPointerException.class,
                () -> new SemiPreciousGem("Opal", 1, 1, 50, null));
    }

    @Test
    void equalsAndHashCodeCompareAllFields() {
        Gem first = new SemiPreciousGem("Garnet", 2.2, 120, 55, GemColor.RED);
        Gem same = new SemiPreciousGem("Garnet", 2.2, 120, 55, GemColor.RED);
        assertEquals(first, first);
        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, "Garnet");
        assertNotEquals(first, new PreciousGem("Garnet", 2.2, 120, 55, GemColor.RED));
        assertNotEquals(first, new SemiPreciousGem("Garnet", 2.3, 120, 55, GemColor.RED));
        assertNotEquals(first, new SemiPreciousGem("Garnet", 2.2, 121, 55, GemColor.RED));
        assertNotEquals(first, new SemiPreciousGem("Garnet", 2.2, 120, 56, GemColor.RED));
        assertNotEquals(first, new SemiPreciousGem("Spinel", 2.2, 120, 55, GemColor.RED));
        assertNotEquals(first, new SemiPreciousGem("Garnet", 2.2, 120, 55, GemColor.BLACK));
    }

    @Test
    void toStringDescribesGem() {
        assertEquals("precious Ruby (RED, 2.00 ct, transparency 70%, value 10200.00)",
                new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED).toString());
        assertEquals("semi-precious Onyx (BLACK, 4.00 ct, transparency 5%, value 200.00)",
                new SemiPreciousGem("Onyx", 4.0, 50, 5, GemColor.BLACK).toString());
    }
}
