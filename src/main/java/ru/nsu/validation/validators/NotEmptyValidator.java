package ru.nsu.validation.validators;

import ru.nsu.validation.exceptions.NotEmptyException;
import ru.nsu.validation.exceptions.UnsupportedDataTypeException;
import ru.nsu.validation.exceptions.ValidationException;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;

public final class NotEmptyValidator implements IValidator<Object> {

    @Override
    public void validate(Object value) throws ValidationException {
        if (value == null) {
            throw new NotEmptyException("Значение не должно быть null");
        }

        // String / StringBuilder / любые CharSequence
        if (value instanceof CharSequence cs) {
            if (cs.length() == 0) {
                throw new NotEmptyException("Строка не должна быть пустой");
            }
            return;
        }

        // Коллекции
        if (value instanceof Collection<?> c) {
            if (c.isEmpty()) {
                throw new NotEmptyException("Коллекция не должна быть пустой");
            }
            return;
        }

        // Map
        if (value instanceof Map<?, ?> m) {
            if (m.isEmpty()) {
                throw new NotEmptyException("Map не должна быть пустой");
            }
            return;
        }

        // Optional
        if (value instanceof Optional<?> o) {
            if (o.isEmpty()) {
                throw new NotEmptyException("Optional не должен быть пустым");
            }
            return;
        }

        // Массивы любых типов (в т.ч. примитивов)
        Class<?> cls = value.getClass();
        if (cls.isArray()) {
            if (Array.getLength(value) == 0) {
                throw new NotEmptyException("Массив не должен быть пустым");
            }
            return;
        }

        // Если дошли сюда — тип не поддержан
        throw new UnsupportedDataTypeException(
                "Тип '" + cls.getName() + "' не поддерживается валидатором NotEmptyValidator"
        );
    }
}
