package com.kovalevskyi.guns.transform;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;

/**
 * Applies an XSL stylesheet to XML documents.
 */
public class XslTransformer {

    private static final Logger LOGGER = LogManager.getLogger(XslTransformer.class);

    private final Transformer transformer;

    /**
     * Creates transformer for the given stylesheet.
     *
     * @param xsl stylesheet source
     * @throws TransformerException if the stylesheet is invalid
     */
    public XslTransformer(Source xsl) throws TransformerException {
        this.transformer = TransformerFactory.newInstance().newTransformer(xsl);
    }

    /**
     * Transforms a document.
     *
     * @param xml    input document
     * @param result output target
     * @throws TransformerException if transformation fails
     */
    public void transform(Source xml, Result result) throws TransformerException {
        transformer.transform(xml, result);
        LOGGER.info("Document {} transformed", xml.getSystemId());
    }
}
