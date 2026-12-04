package com.kovalevskyi.gems.repository;

import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.model.GemColor;
import com.kovalevskyi.gems.model.PreciousGem;
import com.kovalevskyi.gems.model.SemiPreciousGem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Reads gems from a CSV source.
 * Line format: {@code type;name;weight;pricePerCarat;transparency;color},
 * where type is {@code PRECIOUS} or {@code SEMI_PRECIOUS}.
 * Empty lines and lines starting with {@code #} are skipped.
 */
public class CsvGemRepository implements GemRepository {

    private static final String SEPARATOR = ";";
    private static final int FIELD_COUNT = 6;

    private final InputStreamSupplier source;

    /**
     * Creates repository that reads data from the given source.
     *
     * @param source supplier of the input stream with CSV data
     */
    public CsvGemRepository(InputStreamSupplier source) {
        this.source = source;
    }

    /**
     * Creates repository that reads data from a classpath resource.
     *
     * @param resourceName name of the resource
     * @return repository
     */
    public static CsvGemRepository fromResource(String resourceName) {
        return new CsvGemRepository(() -> {
            InputStream in = CsvGemRepository.class.getClassLoader().getResourceAsStream(resourceName);
            if (in == null) {
                throw new IOException("Resource not found: " + resourceName);
            }
            return in;
        });
    }

    @Override
    public List<Gem> findAll() {
        List<Gem> gems = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(source.open(), StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (!trimmed.isEmpty() && !trimmed.startsWith("#")) {
                    gems.add(parseLine(trimmed, lineNumber));
                }
            }
        } catch (IOException e) {
            throw new GemDataException("Cannot read gems data", e);
        }
        return gems;
    }

    private Gem parseLine(String line, int lineNumber) {
        String[] fields = line.split(SEPARATOR);
        if (fields.length != FIELD_COUNT) {
            throw new GemDataException("Line " + lineNumber + ": expected " + FIELD_COUNT + " fields");
        }
        try {
            String type = fields[0].trim().toUpperCase(Locale.ROOT);
            String name = fields[1].trim();
            double weight = Double.parseDouble(fields[2].trim());
            double price = Double.parseDouble(fields[3].trim());
            int transparency = Integer.parseInt(fields[4].trim());
            GemColor color = GemColor.valueOf(fields[5].trim().toUpperCase(Locale.ROOT));
            switch (type) {
                case "PRECIOUS":
                    return new PreciousGem(name, weight, price, transparency, color);
                case "SEMI_PRECIOUS":
                    return new SemiPreciousGem(name, weight, price, transparency, color);
                default:
                    throw new GemDataException("Line " + lineNumber + ": unknown gem type " + type);
            }
        } catch (IllegalArgumentException e) {
            throw new GemDataException("Line " + lineNumber + ": " + e.getMessage(), e);
        }
    }

    /**
     * Supplier of an input stream that may throw {@link IOException}.
     */
    @FunctionalInterface
    public interface InputStreamSupplier {

        /**
         * Opens the stream.
         *
         * @return opened stream
         * @throws IOException if the stream cannot be opened
         */
        InputStream open() throws IOException;
    }
}
