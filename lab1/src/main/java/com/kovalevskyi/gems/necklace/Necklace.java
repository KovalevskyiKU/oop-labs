package com.kovalevskyi.gems.necklace;

import com.kovalevskyi.gems.model.Gem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Necklace made of gems.
 */
public class Necklace {

    private final String name;
    private final List<Gem> gems = new ArrayList<>();

    /**
     * Creates an empty necklace.
     *
     * @param name necklace name
     */
    public Necklace(String name) {
        this.name = Objects.requireNonNull(name, "Name must not be null");
    }

    /**
     * Adds a gem to the necklace.
     *
     * @param gem gem to add
     */
    public void addGem(Gem gem) {
        gems.add(Objects.requireNonNull(gem, "Gem must not be null"));
    }

    public String getName() {
        return name;
    }

    /**
     * Returns gems of the necklace in their current order.
     *
     * @return unmodifiable list of gems
     */
    public List<Gem> getGems() {
        return Collections.unmodifiableList(gems);
    }

    /**
     * Calculates total weight of all gems.
     *
     * @return weight in carats
     */
    public double getTotalWeight() {
        return gems.stream().mapToDouble(Gem::getWeightCarats).sum();
    }

    /**
     * Calculates total value of all gems.
     *
     * @return total value
     */
    public double getTotalValue() {
        return gems.stream().mapToDouble(Gem::calculateValue).sum();
    }

    /**
     * Sorts gems of the necklace by value, from the most valuable one.
     */
    public void sortByValue() {
        gems.sort(Comparator.comparingDouble(Gem::calculateValue).reversed());
    }

    /**
     * Finds gems whose transparency lies in the given range (inclusive).
     *
     * @param min minimum transparency in percent
     * @param max maximum transparency in percent
     * @return gems in the range
     */
    public List<Gem> findByTransparency(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Minimum must not exceed maximum");
        }
        return gems.stream()
                .filter(g -> g.getTransparency() >= min && g.getTransparency() <= max)
                .collect(Collectors.toList());
    }
}
