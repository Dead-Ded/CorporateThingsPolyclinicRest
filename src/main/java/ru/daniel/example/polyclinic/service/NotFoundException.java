package ru.daniel.example.polyclinic.service;

// сущность не найдена в БД, REST вернет 404
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}