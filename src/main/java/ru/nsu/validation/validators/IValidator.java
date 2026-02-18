package ru.nsu.validation.validators;

import ru.nsu.validation.exceptions.ValidationException;

public interface IValidator<T> {
    void validate(T value) throws ValidationException;
}
