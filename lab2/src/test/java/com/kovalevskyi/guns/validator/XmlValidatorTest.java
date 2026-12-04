package com.kovalevskyi.guns.validator;

import com.kovalevskyi.guns.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.xml.sax.SAXException;

import javax.xml.transform.stream.StreamSource;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XmlValidatorTest {

    private XmlValidator validator;

    @BeforeEach
    void setUp() throws SAXException {
        validator = new XmlValidator(new StreamSource(TestData.url("guns.xsd").toString()));
    }

    @Test
    void acceptsValidDocument() {
        assertTrue(validator.isValid(new StreamSource(TestData.url("guns.xml").toString())));
    }

    @Test
    void rejectsValueOutOfBounds() {
        assertFalse(validator.isValid(new StreamSource(TestData.url("invalid-guns.xml").toString())));
    }

    @Test
    void rejectsUnknownEnumerationValue() {
        assertFalse(validator.isValid(new StreamSource(TestData.url("bad-value-guns.xml").toString())));
    }

    @Test
    void rejectsDuplicateIdAndMissingAttribute() {
        String gun = "<model>M</model><origin>O</origin><ttc><firing-range>far</firing-range>"
                + "<sighting-range>1</sighting-range><clip>true</clip><optics>true</optics></ttc>"
                + "<material>steel</material></gun>";
        String duplicateId = "<guns><gun id=\"a\" handy=\"one-handed\">" + gun
                + "<gun id=\"a\" handy=\"one-handed\">" + gun + "</guns>";
        String missingHandy = "<guns><gun id=\"a\">" + gun + "</guns>";
        assertFalse(validator.isValid(new StreamSource(new StringReader(duplicateId))));
        assertFalse(validator.isValid(new StreamSource(new StringReader(missingHandy))));
    }

    @Test
    void rejectsMissingDocument() {
        assertFalse(validator.isValid(new StreamSource("file:/missing/guns.xml")));
    }

    @Test
    void failsOnInvalidSchema() {
        assertThrows(SAXException.class,
                () -> new XmlValidator(new StreamSource(new StringReader("<not-a-schema/>"))));
    }
}
