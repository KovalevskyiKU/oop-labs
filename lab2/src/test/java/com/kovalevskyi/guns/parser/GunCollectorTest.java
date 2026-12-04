package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.FiringRange;
import com.kovalevskyi.guns.model.Gun;
import com.kovalevskyi.guns.model.Handy;
import com.kovalevskyi.guns.model.Material;
import com.kovalevskyi.guns.model.Ttc;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GunCollectorTest {

    @Test
    void buildsGunFromEvents() {
        GunCollector collector = new GunCollector();
        collector.startGun("g9", "two-handed");
        collector.setField("model", " M4 ");
        collector.setField("origin", "USA");
        collector.setField("ttc", "ignored container text");
        collector.setField("firing-range", "medium");
        collector.setField("sighting-range", "600");
        collector.setField("clip", "true");
        collector.setField("optics", "true");
        collector.setField("material", "aluminium");
        collector.setField("unknown", "value");
        collector.endGun();

        assertEquals(List.of(new Gun("g9", "M4", Handy.TWO_HANDED, "USA",
                new Ttc(FiringRange.MEDIUM, 600, true, true), Material.ALUMINIUM)), collector.getGuns());
    }

    @Test
    void ignoresEventsOutsideGun() {
        GunCollector collector = new GunCollector();
        collector.setField("model", "M4");
        collector.endGun();
        assertTrue(collector.getGuns().isEmpty());
    }
}
