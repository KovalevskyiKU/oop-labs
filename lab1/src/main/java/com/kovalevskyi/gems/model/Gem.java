package com.kovalevskyi.gems.model;

import java.util.Locale;
import java.util.Objects;

/**
 * Base class for all gems that can be put into a necklace.
 */
public abstract class Gem {

    /** Minimum transparency in percent. */
    public static final int MIN_TRANSPARENCY = 0;

    /** Maximum transparency in percent. */
    public static final int MAX_TRANSPARENCY = 100;

    private final String name;
    private final double weightCarats;
    private final double pricePerCarat;
    private final int transparency;
    private final GemColor color;

    /**
     * Creates a gem.
     *
     * @param name          gem name
     * @param weightCarats  weight in carats, must be positive
     * @param pricePerCarat base price of one carat, must not be negative
     * @param transparency  transparency in percent (0-100)
     * @param color         gem color
     */
    protected Gem(String name, double weightCarats, double pricePerCarat,
            int transparency, GemColor color) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Gem name must not be empty");
        }
        if (weightCarats <= 0) {
            throw new IllegalArgumentException("Weight must be positive: " + weightCarats);
        }
        if (pricePerCarat < 0) {
            throw new IllegalArgumentException("Price must not be negative: " + pricePerCarat);
        }
        if (transparency < MIN_TRANSPARENCY || transparency > MAX_TRANSPARENCY) {
            throw new IllegalArgumentException("Transparency must be in range 0-100: " + transparency);
        }
        this.name = name;
        this.weightCarats = weightCarats;
        this.pricePerCarat = pricePerCarat;
        this.transparency = transparency;
        this.color = Objects.requireNonNull(color, "Color must not be null");
    }

    /**
     * Calculates the value (cost) of the gem.
     *
     * @return gem value
     */
    public abstract double calculateValue();

    /**
     * Tells whether the gem belongs to precious stones.
     *
     * @return {@code true} for precious gems
     */
    public abstract boolean isPrecious();

    public String getName() {
        return name;
    }

    public double getWeightCarats() {
        return weightCarats;
    }

    public double getPricePerCarat() {
        return pricePerCarat;
    }

    public int getTransparency() {
        return transparency;
    }

    public GemColor getColor() {
        return color;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Gem gem = (Gem) o;
        return Double.compare(gem.weightCarats, weightCarats) == 0
                && Double.compare(gem.pricePerCarat, pricePerCarat) == 0
                && transparency == gem.transparency
                && name.equals(gem.name)
                && color == gem.color;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, weightCarats, pricePerCarat, transparency, color);
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s %s (%s, %.2f ct, transparency %d%%, value %.2f)",
                isPrecious() ? "precious" : "semi-precious", name, color,
                weightCarats, transparency, calculateValue());
    }
}
