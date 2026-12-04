package com.kovalevskyi.guns.comparator;

import com.kovalevskyi.guns.model.Gun;

import java.util.Comparator;

/**
 * Comparators for sorting guns.
 */
public final class GunComparators {

    /** By model name. */
    public static final Comparator<Gun> BY_MODEL = Comparator.comparing(Gun::getModel);

    /** By country of origin, then by model name. */
    public static final Comparator<Gun> BY_ORIGIN_THEN_MODEL =
            Comparator.comparing(Gun::getOrigin).thenComparing(BY_MODEL);

    /** By sighting range, from the longest one. */
    public static final Comparator<Gun> BY_SIGHTING_RANGE_DESC =
            Comparator.comparingInt((Gun gun) -> gun.getTtc().getSightingRange()).reversed();

    private GunComparators() {
    }
}
