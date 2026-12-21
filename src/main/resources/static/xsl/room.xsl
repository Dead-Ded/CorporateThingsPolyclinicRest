<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/rooms">
        <html>
            <head>
                <title>Палаты</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Палаты</h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr><th>ID</th><th>Номер</th><th>Этаж</th><th>Вместимость</th></tr>
                    <xsl:for-each select="room">
                        <tr>
                            <td><a href="/api/rooms/{id}"><xsl:value-of select="id"/></a></td>
                            <td><xsl:value-of select="roomNumber"/></td>
                            <td><xsl:value-of select="floor"/></td>
                            <td><xsl:value-of select="capacity"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>

    <xsl:template match="/room">
        <html>
            <head>
                <title>Палата</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Палата <xsl:value-of select="roomNumber"/></h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr><th>ID</th><td><xsl:value-of select="id"/></td></tr>
                    <tr><th>Номер</th><td><xsl:value-of select="roomNumber"/></td></tr>
                    <tr><th>Этаж</th><td><xsl:value-of select="floor"/></td></tr>
                    <tr><th>Вместимость</th><td><xsl:value-of select="capacity"/></td></tr>
                </table>
                <p><a href="/api/rooms">Назад к списку палат</a></p>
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