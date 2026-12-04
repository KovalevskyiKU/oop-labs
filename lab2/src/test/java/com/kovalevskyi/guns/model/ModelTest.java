package com.kovalevskyi.guns.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelTest {

    @Test
    void enumsAreMappedToXmlValues() {
        assertEquals(Handy.TWO_HANDED, Handy.fromXml("two-handed"));
        assertEquals("one-handed", Handy.ONE_HANDED.getXmlValue());
        assertEquals(FiringRange.FAR, FiringRange.fromXml("far"));
        assertEquals(Material.TITANIUM, Material.fromXml("titanium"));
        assertEquals("wood", Material.WOOD.getXmlValue());
        assertThrows(IllegalArgumentException.class, () -> Material.fromXml("plastic"));
        assertThrows(IllegalArgumentException.class, () -> Handy.fromXml(null));
    }

    @Test
    void firingRangeHasDistanceBounds() {
        assertEquals(0, FiringRange.CLOSE.getMinMeters());
        assertEquals(500, FiringRange.CLOSE.getMaxMeters());
        assertEquals(500, FiringRange.MEDIUM.getMinMeters());
        assertEquals(1000, FiringRange.MEDIUM.getMaxMeters());
        assertEquals(1000, FiringRange.FAR.getMinMeters());
        assertEquals(Integer.MAX_VALUE, FiringRange.FAR.getMaxMeters());
    }

    @Test
    void settersAndGettersWork() {
        Ttc ttc = new Ttc();
        ttc.setFiringRange(FiringRange.MEDIUM);
        ttc.setSightingRange(700);
        ttc.setClip(true);
        ttc.setOptics(false);
        Gun gun = new Gun();
        gun.setId("g1");
        gun.setModel("SKS");
        gun.setHandy(Handy.TWO_HANDED);
        gun.setOrigin("USSR");
        gun.setTtc(ttc);
        gun.setMaterial(Material.WOOD);

        assertEquals("g1", gun.getId());
        assertEquals("SKS", gun.getModel());
        assertEquals(Handy.TWO_HANDED, gun.getHandy());
        assertEquals("USSR", gun.getOrigin());
        assertEquals(Material.WOOD, gun.getMaterial());
        assertEquals(FiringRange.MEDIUM, gun.getTtc().getFiringRange());
        assertEquals(700, gun.getTtc().getSightingRange());
        assertTrue(gun.getTtc().hasClip());
        assertFalse(gun.getTtc().hasOptics());
    }

    @Test
    void equalsHashCodeAndToStringUseAllFields() {
        Ttc ttc = new Ttc(FiringRange.CLOSE, 50, true, false);
        Gun gun = new Gun("g1", "Glock 17", Handy.ONE_HANDED, "Austria", ttc, Material.POLYMER);
        Gun same = new Gun("g1", "Glock 17", Handy.ONE_HANDED, "Austria",
                new Ttc(FiringRange.CLOSE, 50, true, false), Material.POLYMER);

        assertEquals(gun, gun);
        assertEquals(gun, same);
        assertEquals(gun.hashCode(), same.hashCode());
        assertNotEquals(gun, null);
        assertNotEquals(gun, "gun");
        assertNotEquals(gun, new Gun("g2", "Glock 17", Handy.ONE_HANDED, "Austria", ttc, Material.POLYMER));
        assertNotEquals(gun, new Gun("g1", "Glock 19", Handy.ONE_HANDED, "Austria", ttc, Material.POLYMER));
        assertNotEquals(gun, new Gun("g1", "Glock 17", Handy.TWO_HANDED, "Austria", ttc, Material.POLYMER));
        assertNotEquals(gun, new Gun("g1", "Glock 17", Handy.ONE_HANDED, "USA", ttc, Material.POLYMER));
        assertNotEquals(gun, new Gun("g1", "Glock 17", Handy.ONE_HANDED, "Austria",
                new Ttc(FiringRange.CLOSE, 50, true, true), Material.POLYMER));
        assertNotEquals(gun, new Gun("g1", "Glock 17", Handy.ONE_HANDED, "Austria", ttc, Material.STEEL));

        assertEquals(ttc, ttc);
        assertNotEquals(ttc, null);
        assertNotEquals(ttc, "ttc");
        assertNotEquals(ttc, new Ttc(FiringRange.FAR, 50, true, false));
        assertNotEquals(ttc, new Ttc(FiringRange.CLOSE, 51, true, false));
        assertNotEquals(ttc, new Ttc(FiringRange.CLOSE, 50, false, false));
        assertEquals("Gun{id='g1', model='Glock 17', handy=ONE_HANDED, origin='Austria', "
                + "Ttc{firingRange=CLOSE, sightingRange=50, clip=true, optics=false}, material=POLYMER}",
                gun.toString());
    }
}
