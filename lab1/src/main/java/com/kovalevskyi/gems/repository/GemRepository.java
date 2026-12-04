package com.kovalevskyi.gems.repository;

import com.kovalevskyi.gems.model.Gem;

import java.util.List;

/**
 * Source of gems available to a jeweler.
 */
public interface GemRepository {

    /**
     * Returns all available gems.
     *
     * @return list of gems
     */
    List<Gem> findAll();
}
