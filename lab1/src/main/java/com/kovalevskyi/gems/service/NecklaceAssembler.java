package com.kovalevskyi.gems.service;

import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.necklace.Necklace;
import com.kovalevskyi.gems.repository.GemRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Selects gems from a repository for a necklace.
 * The most valuable gems are chosen first while they fit into the budget
 * and the maximum number of stones; chosen gems keep the order of the stock.
 */
public class NecklaceAssembler {

    private final GemRepository repository;

    /**
     * Creates an assembler.
     *
     * @param repository source of gems
     */
    public NecklaceAssembler(GemRepository repository) {
        this.repository = Objects.requireNonNull(repository, "Repository must not be null");
    }

    /**
     * Assembles a necklace.
     *
     * @param name      necklace name
     * @param budget    maximum total value
     * @param maxStones maximum number of gems
     * @return assembled necklace
     */
    public Necklace assemble(String name, double budget, int maxStones) {
        if (budget < 0 || maxStones < 0) {
            throw new IllegalArgumentException("Budget and number of stones must not be negative");
        }
        List<Gem> stock = repository.findAll();
        List<Gem> candidates = new ArrayList<>(stock);
        candidates.sort(Comparator.comparingDouble(Gem::calculateValue).reversed());

        Set<Gem> selected = Collections.newSetFromMap(new IdentityHashMap<>());
        double spent = 0;
        for (Gem gem : candidates) {
            if (selected.size() == maxStones) {
                break;
            }
            if (spent + gem.calculateValue() <= budget) {
                selected.add(gem);
                spent += gem.calculateValue();
            }
        }

        Necklace necklace = new Necklace(name);
        stock.stream().filter(selected::contains).forEach(necklace::addGem);
        return necklace;
    }
}
