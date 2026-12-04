package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.model.Gun;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.io.InputStream;
import java.util.List;

/**
 * StAX implementation of {@link GunParser}.
 */
public class GunStaxParser implements GunParser {

    private static final Logger LOGGER = LogManager.getLogger(GunStaxParser.class);

    @Override
    public List<Gun> parse(InputStream input) throws GunParseException {
        GunCollector collector = new GunCollector();
        XMLStreamReader reader = null;
        try {
            reader = XMLInputFactory.newInstance().createXMLStreamReader(input);
            StringBuilder text = new StringBuilder();
            while (reader.hasNext()) {
                int event = reader.next();
                if (event == XMLStreamConstants.START_ELEMENT) {
                    text.setLength(0);
                    if (GunXmlTag.GUN.getValue().equals(reader.getLocalName())) {
                        collector.startGun(reader.getAttributeValue(null, GunXmlTag.ID.getValue()),
                                reader.getAttributeValue(null, GunXmlTag.HANDY.getValue()));
                    }
                } else if (event == XMLStreamConstants.CHARACTERS) {
                    text.append(reader.getText());
                } else if (event == XMLStreamConstants.END_ELEMENT) {
                    if (GunXmlTag.GUN.getValue().equals(reader.getLocalName())) {
                        collector.endGun();
                    } else {
                        collector.setField(reader.getLocalName(), text.toString());
                    }
                    text.setLength(0);
                }
            }
        } catch (XMLStreamException e) {
            throw new GunParseException("StAX parsing failed", e);
        } catch (IllegalArgumentException e) {
            throw new GunParseException("Invalid gun data", e);
        } finally {
            closeQuietly(reader);
        }
        LOGGER.info("StAX parser read {} guns", collector.getGuns().size());
        return collector.getGuns();
    }

    private static void closeQuietly(XMLStreamReader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (XMLStreamException e) {
                LOGGER.warn("Cannot close StAX reader", e);
            }
        }
    }
}
