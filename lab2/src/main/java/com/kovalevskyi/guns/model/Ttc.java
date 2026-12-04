package com.kovalevskyi.guns.model;

import java.util.Objects;

/**
 * Tactical and technical characteristics of a gun.
 */
public class Ttc {

    private FiringRange firingRange;
    private int sightingRange;
    private boolean clip;
    private boolean optics;

    public Ttc() {
    }

    /**
     * Creates characteristics.
     *
     * @param firingRange   firing range category
     * @param sightingRange sighting range in meters
     * @param clip          whether the gun has a magazine
     * @param optics        whether the gun has optics
     */
    public Ttc(FiringRange firingRange, int sightingRange, boolean clip, boolean optics) {
        this.firingRange = firingRange;
        this.sightingRange = sightingRange;
        this.clip = clip;
        this.optics = optics;
    }

    public FiringRange getFiringRange() {
        return firingRange;
    }

    public void setFiringRange(FiringRange firingRange) {
        this.firingRange = firingRange;
    }

    public int getSightingRange() {
        return sightingRange;
    }

    public void setSightingRange(int sightingRange) {
        this.sightingRange = sightingRange;
    }

    public boolean hasClip() {
        return clip;
    }

    public void setClip(boolean clip) {
        this.clip = clip;
    }

    public boolean hasOptics() {
        return optics;
    }

    public void setOptics(boolean optics) {
        this.optics = optics;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Ttc ttc = (Ttc) o;
        return sightingRange == ttc.sightingRange && clip == ttc.clip
                && optics == ttc.optics && firingRange == ttc.firingRange;
    }

    @Override
    public int hashCode() {
        return Objects.hash(firingRange, sightingRange, clip, optics);
    }

    @Override
    public String toString() {
        return "Ttc{firingRange=" + firingRange + ", sightingRange=" + sightingRange
                + ", clip=" + clip + ", optics=" + optics + '}';
    }
}
