package ru.nsu.validation.validators;

import ru.nsu.validation.exceptions.NotEmptyException;
import ru.nsu.validation.exceptions.ValidationException;

public class StringNotEmptyValidator implements IValidator<String> {
    @Override
    public void validate(String value) throws ValidationException {
        if (value == null) {
            throw new NotEmptyException("String поле null");
        }
        if (value.isEmpty()) {
            throw new NotEmptyException("String поле пустое");
        }
    }
}
