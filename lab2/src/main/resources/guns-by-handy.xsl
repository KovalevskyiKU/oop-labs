<?xml version="1.0" encoding="UTF-8"?>
<!-- Splits the list of guns into sublists by the "handy" attribute. -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="xml" indent="yes" encoding="UTF-8"/>
    <xsl:strip-space elements="*"/>

    <xsl:key name="guns-by-handy" match="gun" use="@handy"/>

    <xsl:template match="/guns">
        <guns>
            <xsl:for-each select="gun[generate-id() = generate-id(key('guns-by-handy', @handy)[1])]">
                <xsl:element name="{@handy}">
                    <xsl:apply-templates select="key('guns-by-handy', @handy)" mode="copy"/>
                </xsl:element>
            </xsl:for-each>
        </guns>
    </xsl:template>

    <!-- Copies elements without namespace declarations of the source document. -->
    <xsl:template match="*" mode="copy">
        <xsl:element name="{local-name()}">
            <xsl:copy-of select="@*"/>
            <xsl:apply-templates mode="copy"/>
        </xsl:element>
    </xsl:template>
</xsl:stylesheet>
