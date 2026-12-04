package com.kovalevskyi.guns;

import com.kovalevskyi.guns.model.FiringRange;
import com.kovalevskyi.guns.model.Gun;
import com.kovalevskyi.guns.model.Handy;
import com.kovalevskyi.guns.model.Material;
import com.kovalevskyi.guns.model.Ttc;

import java.io.InputStream;
import java.net.URL;
import java.util.List;

/**
 * Expected content of guns.xml and helpers for test resources.
 */
public final class TestData {

    public static final Gun GLOCK = new Gun("g1", "Glock 17", Handy.ONE_HANDED, "Austria",
            new Ttc(FiringRange.CLOSE, 50, true, false), Material.POLYMER);
    public static final Gun AK = new Gun("g2", "AK-74", Handy.TWO_HANDED, "USSR",
            new Ttc(FiringRange.MEDIUM, 1000, true, false), Material.STEEL);
    public static final Gun BARRETT = new Gun("g3", "Barrett M82", Handy.TWO_HANDED, "USA",
            new Ttc(FiringRange.FAR, 1800, true, true), Material.STEEL);
    public static final Gun COLT = new Gun("g4", "Colt Python", Handy.ONE_HANDED, "USA",
            new Ttc(FiringRange.CLOSE, 45, false, false), Material.STEEL);
    public static final Gun FORT_221 = new Gun("g5", "Fort-221", Handy.TWO_HANDED, "Ukraine",
            new Ttc(FiringRange.MEDIUM, 800, true, true), Material.ALUMINIUM);
    public static final Gun FORT_12 = new Gun("g6", "Fort-12", Handy.ONE_HANDED, "Ukraine",
            new Ttc(FiringRange.CLOSE, 50, true, false), Material.STEEL);

    public static final List<Gun> ALL = List.of(GLOCK, AK, BARRETT, COLT, FORT_221, FORT_12);

    private TestData() {
    }

    public static URL url(String name) {
        return TestData.class.getClassLoader().getResource(name);
    }

    public static InputStream stream(String name) {
        return TestData.class.getClassLoader().getResourceAsStream(name);
    }
}
