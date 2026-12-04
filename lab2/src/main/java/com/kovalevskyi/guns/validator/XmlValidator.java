package com.kovalevskyi.guns.validator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.IOException;

/**
 * Validates XML documents against an XSD schema.
 */
public class XmlValidator {

    private static final Logger LOGGER = LogManager.getLogger(XmlValidator.class);

    private final Schema schema;

    /**
     * Creates validator for the given schema.
     *
     * @param xsd schema source
     * @throws SAXException if the schema itself is invalid
     */
    public XmlValidator(Source xsd) throws SAXException {
        this.schema = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI).newSchema(xsd);
    }

    /**
     * Validates a document.
     *
     * @param xml document source
     * @return {@code true} if the document is valid
     */
    public boolean isValid(Source xml) {
        try {
            schema.newValidator().validate(xml);
            LOGGER.info("Document {} is valid", xml.getSystemId());
            return true;
        } catch (SAXException | IOException e) {
            LOGGER.error("Document {} is invalid: {}", xml.getSystemId(), e.getMessage());
            return false;
        }
    }
}
