package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.FiringRange;
import com.kovalevskyi.guns.model.Gun;
import com.kovalevskyi.guns.model.Handy;
import com.kovalevskyi.guns.model.Material;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds {@link Gun} objects from parsing events.
 * Shared by SAX, DOM and StAX parsers so that the mapping of XML data
 * to object fields is written only once.
 */
public class GunCollector {

    private final List<Gun> guns = new ArrayList<>();
    private Gun current;

    /**
     * Starts a new gun.
     *
     * @param id    value of the {@code id} attribute
     * @param handy value of the {@code handy} attribute
     */
    public void startGun(String id, String handy) {
        current = new Gun();
        current.setId(id);
        current.setHandy(Handy.fromXml(handy));
    }

    /**
     * Applies text content of a child element to the current gun.
     * Container elements and unknown elements are ignored.
     *
     * @param elementName element name
     * @param text        element text
     */
    public void setField(String elementName, String text) {
        if (current == null) {
            return;
        }
        String value = text.trim();
        GunXmlTag.fromValue(elementName).ifPresent(tag -> apply(tag, value));
    }

    private void apply(GunXmlTag tag, String value) {
        switch (tag) {
            case MODEL:
                current.setModel(value);
                break;
            case ORIGIN:
                current.setOrigin(value);
                break;
            case FIRING_RANGE:
                current.getTtc().setFiringRange(FiringRange.fromXml(value));
                break;
            case SIGHTING_RANGE:
                current.getTtc().setSightingRange(Integer.parseInt(value));
                break;
            case CLIP:
                current.getTtc().setClip(Boolean.parseBoolean(value));
                break;
            case OPTICS:
                current.getTtc().setOptics(Boolean.parseBoolean(value));
                break;
            case MATERIAL:
                current.setMaterial(Material.fromXml(value));
                break;
            default:
                break;
        }
    }

    /**
     * Finishes the current gun and adds it to the result.
     */
    public void endGun() {
        if (current != null) {
            guns.add(current);
            current = null;
        }
    }

    public List<Gun> getGuns() {
        return guns;
    }
}
