package com.kovalevskyi.guns.comparator;

import com.kovalevskyi.guns.model.Gun;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static com.kovalevskyi.guns.TestData.AK;
import static com.kovalevskyi.guns.TestData.ALL;
import static com.kovalevskyi.guns.TestData.BARRETT;
import static com.kovalevskyi.guns.TestData.COLT;
import static com.kovalevskyi.guns.TestData.FORT_12;
import static com.kovalevskyi.guns.TestData.FORT_221;
import static com.kovalevskyi.guns.TestData.GLOCK;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GunComparatorsTest {

    private static List<Gun> sorted(java.util.Comparator<Gun> comparator) {
        List<Gun> guns = new ArrayList<>(ALL);
        guns.sort(comparator);
        return guns;
    }

    @Test
    void sortsByModel() {
        assertEquals(List.of(AK, BARRETT, COLT, FORT_12, FORT_221, GLOCK), sorted(GunComparators.BY_MODEL));
    }

    @Test
    void sortsByOriginThenModel() {
        assertEquals(List.of(GLOCK, BARRETT, COLT, AK, FORT_12, FORT_221),
                sorted(GunComparators.BY_ORIGIN_THEN_MODEL));
    }

    @Test
    void sortsBySightingRangeDescending() {
        assertEquals(List.of(BARRETT, AK, FORT_221, GLOCK, FORT_12, COLT),
                sorted(GunComparators.BY_SIGHTING_RANGE_DESC));
    }
}
