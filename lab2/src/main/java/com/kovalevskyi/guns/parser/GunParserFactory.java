package com.kovalevskyi.guns.parser;

/**
 * Creates parsers of the requested type.
 */
public final class GunParserFactory {

    /**
     * Available parser implementations.
     */
    public enum ParserType {
        SAX,
        DOM,
        STAX
    }

    private GunParserFactory() {
    }

    /**
     * Creates parser.
     *
     * @param type parser type
     * @return parser
     */
    public static GunParser create(ParserType type) {
        switch (type) {
            case SAX:
                return new GunSaxParser();
            case DOM:
                return new GunDomParser();
            case STAX:
                return new GunStaxParser();
            default:
                throw new IllegalArgumentException("Unsupported parser type: " + type);
        }
    }
}
