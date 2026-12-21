<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/patients">
        <html>
            <head>
                <title>Пациенты</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Пациенты</h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>ФИО</th>
                        <th>Дата рождения</th>
                        <th>Врач</th>
                        <th>Палата</th>
                    </tr>
                    <xsl:for-each select="patient">
                        <tr>
                            <td><a href="/api/patients/{id}"><xsl:value-of select="id"/></a></td>
                            <td><xsl:value-of select="fullName"/></td>
                            <td><xsl:value-of select="birthDate"/></td>
                            <td>
                                <xsl:choose>
                                    <xsl:when test="doctor/id">
                                        <a href="/api/doctors/{doctor/id}"><xsl:value-of select="doctor/fullName"/></a>
                                    </xsl:when>
                                    <xsl:otherwise>-</xsl:otherwise>
                                </xsl:choose>
                            </td>
                            <td>
                                <xsl:choose>
                                    <xsl:when test="room/id">
                                        <a href="/api/rooms/{room/id}"><xsl:value-of select="room/roomNumber"/></a>
                                    </xsl:when>
                                    <xsl:otherwise>-</xsl:otherwise>
                                </xsl:choose>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>
            </body>
        </html>
    </xsl:template>

    <xsl:template match="/patient">
        <html>
            <head>
                <title>Пациент</title>
                <link rel="stylesheet" type="text/css" href="/css/style.css"/>
            </head>
            <body>
                <h1>Пациент: <xsl:value-of select="fullName"/></h1>
                <xsl:call-template name="menu"/>
                <table>
                    <tr><th>ID</th><td><xsl:value-of select="id"/></td></tr>
                    <tr><th>ФИО</th><td><xsl:value-of select="fullName"/></td></tr>
                    <tr><th>Дата рождения</th><td><xsl:value-of select="birthDate"/></td></tr>
                    <tr>
                        <th>Врач</th>
                        <td>
                            <xsl:choose>
                                <xsl:when test="doctor/id">
                                    <a href="/api/doctors/{doctor/id}"><xsl:value-of select="doctor/fullName"/> (<xsl:value-of select="doctor/specialty"/>)</a>
                                </xsl:when>
                                <xsl:otherwise>не назначен</xsl:otherwise>
                            </xsl:choose>
                        </td>
                    </tr>
                    <tr>
                        <th>Палата</th>
                        <td>
                            <xsl:choose>
                                <xsl:when test="room/id">
                                    <a href="/api/rooms/{room/id}"><xsl:value-of select="room/roomNumber"/> (этаж <xsl:value-of select="room/floor"/>)</a>
                                </xsl:when>
                                <xsl:otherwise>не назначена</xsl:otherwise>
                            </xsl:choose>
                        </td>
                    </tr>
                </table>
                <p><a href="/api/patients">Назад к списку пациентов</a></p>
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