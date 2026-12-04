package com.kovalevskyi.guns;

import com.kovalevskyi.guns.comparator.GunComparators;
import com.kovalevskyi.guns.model.Gun;
import com.kovalevskyi.guns.parser.GunParseException;
import com.kovalevskyi.guns.parser.GunParser;
import com.kovalevskyi.guns.parser.GunParserFactory;
import com.kovalevskyi.guns.parser.GunParserFactory.ParserType;
import com.kovalevskyi.guns.transform.XslTransformer;
import com.kovalevskyi.guns.validator.XmlValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.SAXException;

import javax.xml.transform.TransformerException;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Validates guns.xml, parses it with SAX, DOM and StAX, sorts guns
 * and transforms the document with XSL.
 */
public final class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    private Main() {
    }

    /**
     * Runs the application.
     *
     * @param args optional path of the transformed output file
     * @throws Exception if any step fails
     */
    public static void main(String[] args) throws Exception {
        Path output = Paths.get(args.length > 0 ? args[0] : "build/guns-by-handy.xml");
        run(resource("guns.xml"), resource("guns.xsd"), resource("guns-by-handy.xsl"), output);
    }

    /**
     * Performs all steps of the task.
     *
     * @param xml    guns document
     * @param xsd    schema
     * @param xsl    stylesheet
     * @param output transformed document file
     * @return guns read by the last parser, sorted by model
     * @throws SAXException         if the schema is invalid
     * @throws GunParseException    if parsing fails
     * @throws TransformerException if transformation fails
     * @throws IOException          if the document cannot be read
     */
    static List<Gun> run(URL xml, URL xsd, URL xsl, Path output)
            throws SAXException, GunParseException, TransformerException, IOException {
        if (!new XmlValidator(new StreamSource(xsd.toString())).isValid(new StreamSource(xml.toString()))) {
            throw new IllegalStateException("guns.xml does not match guns.xsd");
        }

        List<Gun> guns = new ArrayList<>();
        for (ParserType type : ParserType.values()) {
            GunParser parser = GunParserFactory.create(type);
            try (InputStream input = xml.openStream()) {
                guns = new ArrayList<>(parser.parse(input));
            }
        }

        guns.sort(GunComparators.BY_MODEL);
        LOGGER.info("Sorted by model:");
        guns.forEach(gun -> LOGGER.info("  {}", gun));

        List<Gun> byRange = new ArrayList<>(guns);
        byRange.sort(GunComparators.BY_SIGHTING_RANGE_DESC);
        LOGGER.info("Longest sighting range: {}", byRange.get(0).getModel());

        File outputFile = output.toFile();
        if (outputFile.getParentFile() != null) {
            outputFile.getParentFile().mkdirs();
        }
        new XslTransformer(new StreamSource(xsl.toString()))
                .transform(new StreamSource(xml.toString()), new StreamResult(outputFile));
        LOGGER.info("Grouped document written to {}", output.toAbsolutePath());
        return guns;
    }

    private static URL resource(String name) {
        return Main.class.getClassLoader().getResource(name);
    }
}
