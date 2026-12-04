package com.kovalevskyi.gems;

import com.kovalevskyi.gems.config.AppConfig;
import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.necklace.Necklace;
import com.kovalevskyi.gems.repository.CsvGemRepository;
import com.kovalevskyi.gems.repository.GemRepository;
import com.kovalevskyi.gems.service.NecklaceAssembler;

import java.io.PrintStream;
import java.util.List;
import java.util.Locale;

/**
 * Console entry point: assembles a necklace, prints its weight and value,
 * sorts gems by value and searches gems by transparency.
 */
public final class Main {

    private static final String CONFIG_FILE = "necklace.properties";

    private Main() {
    }

    /**
     * Runs the application.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        AppConfig config = AppConfig.fromResource(CONFIG_FILE);
        run(CsvGemRepository.fromResource(config.getGemsFile()), config, System.out);
    }

    /**
     * Performs all steps of the task and prints results.
     *
     * @param repository source of gems
     * @param config     initialization parameters
     * @param out        output stream
     */
    static void run(GemRepository repository, AppConfig config, PrintStream out) {
        Necklace necklace = new NecklaceAssembler(repository)
                .assemble(config.getNecklaceName(), config.getBudget(), config.getMaxStones());

        out.println("Necklace \"" + necklace.getName() + "\":");
        printGems(necklace.getGems(), out);
        out.printf(Locale.ROOT, "Total weight: %.2f ct%n", necklace.getTotalWeight());
        out.printf(Locale.ROOT, "Total value: %.2f%n", necklace.getTotalValue());

        necklace.sortByValue();
        out.println("Sorted by value:");
        printGems(necklace.getGems(), out);

        out.printf("Transparency %d-%d%%:%n", config.getMinTransparency(), config.getMaxTransparency());
        printGems(necklace.findByTransparency(config.getMinTransparency(), config.getMaxTransparency()), out);
    }

    private static void printGems(List<Gem> gems, PrintStream out) {
        if (gems.isEmpty()) {
            out.println("  (none)");
        }
        for (Gem gem : gems) {
            out.println("  " + gem);
        }
    }
}
