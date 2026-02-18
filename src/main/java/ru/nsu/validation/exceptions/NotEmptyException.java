package ru.nsu.validation.exceptions;

public class NotEmptyException extends ValidationException {
    public NotEmptyException(String message) {
        super(message);
    }
}