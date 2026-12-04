package com.kovalevskyi.guns.model;

import java.util.Objects;

/**
 * Firearm described by the {@code gun} element of guns.xsd.
 */
public class Gun {

    private String id;
    private String model;
    private Handy handy;
    private String origin;
    private Ttc ttc = new Ttc();
    private Material material;

    public Gun() {
    }

    /**
     * Creates a gun with all fields.
     *
     * @param id       unique identifier
     * @param model    model name
     * @param handy    one- or two-handed
     * @param origin   country of origin
     * @param ttc      tactical and technical characteristics
     * @param material material
     */
    public Gun(String id, String model, Handy handy, String origin, Ttc ttc, Material material) {
        this.id = id;
        this.model = model;
        this.handy = handy;
        this.origin = origin;
        this.ttc = ttc;
        this.material = material;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Handy getHandy() {
        return handy;
    }

    public void setHandy(Handy handy) {
        this.handy = handy;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public Ttc getTtc() {
        return ttc;
    }

    public void setTtc(Ttc ttc) {
        this.ttc = ttc;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Gun gun = (Gun) o;
        return Objects.equals(id, gun.id) && Objects.equals(model, gun.model)
                && handy == gun.handy && Objects.equals(origin, gun.origin)
                && Objects.equals(ttc, gun.ttc) && material == gun.material;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, model, handy, origin, ttc, material);
    }

    @Override
    public String toString() {
        return "Gun{id='" + id + "', model='" + model + "', handy=" + handy + ", origin='" + origin
                + "', " + ttc + ", material=" + material + '}';
    }
}
