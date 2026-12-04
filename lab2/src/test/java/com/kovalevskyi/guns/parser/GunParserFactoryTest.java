package com.kovalevskyi.guns.parser;

import com.kovalevskyi.guns.parser.GunParserFactory.ParserType;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class GunParserFactoryTest {

    @Test
    void createsParserOfRequestedType() {
        assertInstanceOf(GunSaxParser.class, GunParserFactory.create(ParserType.SAX));
        assertInstanceOf(GunDomParser.class, GunParserFactory.create(ParserType.DOM));
        assertInstanceOf(GunStaxParser.class, GunParserFactory.create(ParserType.STAX));
    }

    @Test
    void findsTagsByName() {
        assertEquals(Optional.of(GunXmlTag.SIGHTING_RANGE), GunXmlTag.fromValue("sighting-range"));
        assertEquals(Optional.empty(), GunXmlTag.fromValue("caliber"));
        assertEquals("guns", GunXmlTag.GUNS.getValue());
    }
}
