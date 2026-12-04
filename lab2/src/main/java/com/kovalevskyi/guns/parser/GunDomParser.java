package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.Gun;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * DOM implementation of {@link GunParser}.
 */
public class GunDomParser implements GunParser {

    private static final Logger LOGGER = LogManager.getLogger(GunDomParser.class);

    @Override
    public List<Gun> parse(InputStream input) throws GunParseException {
        GunCollector collector = new GunCollector();
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(input);
            NodeList gunNodes = document.getElementsByTagName(GunXmlTag.GUN.getValue());
            for (int i = 0; i < gunNodes.getLength(); i++) {
                Element gun = (Element) gunNodes.item(i);
                collector.startGun(gun.getAttribute(GunXmlTag.ID.getValue()),
                        gun.getAttribute(GunXmlTag.HANDY.getValue()));
                collectFields(gun, collector);
                collector.endGun();
            }
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new GunParseException("DOM parsing failed", e);
        } catch (IllegalArgumentException e) {
            throw new GunParseException("Invalid gun data", e);
        }
        LOGGER.info("DOM parser read {} guns", collector.getGuns().size());
        return collector.getGuns();
    }

    private void collectFields(Element parent, GunCollector collector) {
        NodeList children = parent.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) child;
                collector.setField(element.getTagName(), element.getTextContent());
                collectFields(element, collector);
            }
        }
    }
}
