<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/doctors">
        <html>
            <head>
                <title>Врачи</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Врачи</h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr><th>ID</th><th>ФИО</th><th>Специальность</th></tr>
                    <xsl:for-each select="doctor">
                        <tr>
                            <td><a href="/api/doctors/{id}"><xsl:value-of select="id"/></a></td>
                            <td><xsl:value-of select="fullName"/></td>
                            <td><xsl:value-of select="specialty"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>

    <xsl:template match="/doctor">
        <html>
            <head>
                <title>Врач</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Врач: <xsl:value-of select="fullName"/></h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr><th>ID</th><td><xsl:value-of select="id"/></td></tr>
                    <tr><th>ФИО</th><td><xsl:value-of select="fullName"/></td></tr>
                    <tr><th>Специальность</th><td><xsl:value-of select="specialty"/></td></tr>
                </table>
                <p><a href="/api/doctors">Назад к списку врачей</a></p>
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