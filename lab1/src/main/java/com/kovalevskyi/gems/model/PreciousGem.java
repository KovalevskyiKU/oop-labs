package com.kovalevskyi.gems.model;

/**
 * Precious gem (diamond, ruby, emerald, sapphire etc.).
 * Its value grows with transparency: a fully transparent stone costs twice
 * as much as an opaque one of the same weight.
 */
public class PreciousGem extends Gem {

    /**
     * Creates a precious gem.
     *
     * @param name          gem name
     * @param weightCarats  weight in carats
     * @param pricePerCarat base price of one carat
     * @param transparency  transparency in percent (0-100)
     * @param color         gem color
     */
    public PreciousGem(String name, double weightCarats, double pricePerCarat,
            int transparency, GemColor color) {
        super(name, weightCarats, pricePerCarat, transparency, color);
    }

    @Override
    public double calculateValue() {
        double clarityFactor = 1.0 + getTransparency() / (double) MAX_TRANSPARENCY;
        return getWeightCarats() * getPricePerCarat() * clarityFactor;
    }

    @Override
    public boolean isPrecious() {
        return true;
    }
}
