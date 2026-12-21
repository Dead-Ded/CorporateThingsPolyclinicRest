package ru.daniel.example.polyclinic.rest;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

// тело ошибки: {"message":"..."} или <error><message>...</message></error>
@JacksonXmlRootElement(localName = "error")
public class ApiError {

    private String message;

    public ApiError() {
    }

    public ApiError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}