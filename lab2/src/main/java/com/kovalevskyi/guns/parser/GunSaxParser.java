package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.Gun;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * SAX implementation of {@link GunParser}.
 */
public class GunSaxParser implements GunParser {

    private static final Logger LOGGER = LogManager.getLogger(GunSaxParser.class);

    @Override
    public List<Gun> parse(InputStream input) throws GunParseException {
        GunCollector collector = new GunCollector();
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            factory.newSAXParser().parse(input, new GunHandler(collector));
        } catch (ParserConfigurationException | SAXException | IOException e) {
            throw new GunParseException("SAX parsing failed", e);
        } catch (IllegalArgumentException e) {
            throw new GunParseException("Invalid gun data", e);
        }
        LOGGER.info("SAX parser read {} guns", collector.getGuns().size());
        return collector.getGuns();
    }

    /**
     * Handler that forwards SAX events to {@link GunCollector}.
     */
    private static final class GunHandler extends DefaultHandler {

        private final GunCollector collector;
        private final StringBuilder text = new StringBuilder();

        private GunHandler(GunCollector collector) {
            this.collector = collector;
        }

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) {
            text.setLength(0);
            if (GunXmlTag.GUN.getValue().equals(qName)) {
                collector.startGun(attributes.getValue(GunXmlTag.ID.getValue()),
                        attributes.getValue(GunXmlTag.HANDY.getValue()));
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            text.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            if (GunXmlTag.GUN.getValue().equals(qName)) {
                collector.endGun();
            } else {
                collector.setField(qName, text.toString());
            }
            text.setLength(0);
        }
    }
}
