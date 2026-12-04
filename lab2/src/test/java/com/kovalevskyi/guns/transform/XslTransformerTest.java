package com.kovalevskyi.guns.transform;

import com.kovalevskyi.guns.TestData;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.stream.StreamSource;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class XslTransformerTest {

    @Test
    void groupsGunsByHandy() throws Exception {
        XslTransformer transformer = new XslTransformer(
                new StreamSource(TestData.url("guns-by-handy.xsl").toString()));
        Document result = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();

        transformer.transform(new StreamSource(TestData.url("guns.xml").toString()), new DOMResult(result));

        Element root = result.getDocumentElement();
        assertEquals("guns", root.getTagName());
        assertEquals(2, root.getChildNodes().getLength());
        Element oneHanded = (Element) root.getFirstChild();
        Element twoHanded = (Element) root.getLastChild();
        assertEquals("one-handed", oneHanded.getTagName());
        assertEquals("two-handed", twoHanded.getTagName());
        assertEquals(3, oneHanded.getElementsByTagName("gun").getLength());
        assertEquals(3, twoHanded.getElementsByTagName("gun").getLength());
        assertEquals("g1", ((Element) oneHanded.getFirstChild()).getAttribute("id"));
        assertEquals("", ((Element) oneHanded.getFirstChild()).getAttribute("xmlns:xsi"));
    }

    @Test
    void failsOnInvalidStylesheet() {
        assertThrows(TransformerException.class,
                () -> new XslTransformer(new StreamSource(new StringReader("<broken"))));
    }
}
