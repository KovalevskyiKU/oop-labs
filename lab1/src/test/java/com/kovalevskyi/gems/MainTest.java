package com.kovalevskyi.gems;

import com.kovalevskyi.gems.config.AppConfig;
import com.kovalevskyi.gems.model.GemColor;
import com.kovalevskyi.gems.model.PreciousGem;
import com.kovalevskyi.gems.model.SemiPreciousGem;
import com.kovalevskyi.gems.repository.GemRepository;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MainTest {

    @Test
    void runPrintsNecklaceTotalsSortedGemsAndSearchResult() {
        GemRepository repository = mock(GemRepository.class);
        when(repository.findAll()).thenReturn(List.of(
                new SemiPreciousGem("Onyx", 4.0, 50, 5, GemColor.BLACK),
                new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED)));
        AppConfig config = mock(AppConfig.class);
        when(config.getNecklaceName()).thenReturn("N");
        when(config.getBudget()).thenReturn(20000.0);
        when(config.getMaxStones()).thenReturn(5);
        when(config.getMinTransparency()).thenReturn(90);
        when(config.getMaxTransparency()).thenReturn(100);

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        Main.run(repository, config, new PrintStream(buffer, true, StandardCharsets.UTF_8));

        String ls = System.lineSeparator();
        String onyx = "  semi-precious Onyx (BLACK, 4.00 ct, transparency 5%, value 200.00)" + ls;
        String ruby = "  precious Ruby (RED, 2.00 ct, transparency 70%, value 10200.00)" + ls;
        String expected = "Necklace \"N\":" + ls + onyx + ruby
                + "Total weight: 6.00 ct" + ls
                + "Total value: 10400.00" + ls
                + "Sorted by value:" + ls + ruby + onyx
                + "Transparency 90-100%:" + ls
                + "  (none)" + ls;
        assertEquals(expected, buffer.toString(StandardCharsets.UTF_8));
    }

    @Test
    void mainRunsWithBundledConfiguration() {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String output = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(output.startsWith("Necklace \"Evening necklace\":"));
        assertTrue(output.contains("Total value: 23314.00"));
    }
}
