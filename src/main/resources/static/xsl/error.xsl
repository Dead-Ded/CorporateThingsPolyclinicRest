<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/error">
        <html>
            <head>
                <title>Ошибка</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Ошибка</h1>
                <xsl:call-template name="menu"/>
                <p class="error"><xsl:value-of select="message"/></p>
            </body>
        </html>
    </xsl:template>

    <xsl:template name="menu">
        <nav>
            <a href="/api/patients">Пациенты</a>
            <a href="/api/doctors">Врачи</a>
            <a href="/api/rooms">Палаты</a>
            <a href="/">Веб-интерфейс</a>
        </nav>
    </xsl:template>

</xsl:stylesheet>