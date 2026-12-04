package com.kovalevskyi.gems.model;

/**
 * Semi-precious gem (amethyst, topaz, garnet etc.).
 * Its value depends only on weight and price per carat.
 */
public class SemiPreciousGem extends Gem {

    /**
     * Creates a semi-precious gem.
     *
     * @param name          gem name
     * @param weightCarats  weight in carats
     * @param pricePerCarat price of one carat
     * @param transparency  transparency in percent (0-100)
     * @param color         gem color
     */
    public SemiPreciousGem(String name, double weightCarats, double pricePerCarat,
            int transparency, GemColor color) {
        super(name, weightCarats, pricePerCarat, transparency, color);
    }

    @Override
    public double calculateValue() {
        return getWeightCarats() * getPricePerCarat();
    }

    @Override
    public boolean isPrecious() {
        return false;
    }
}
