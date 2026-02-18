package ru.nsu;

import ru.nsu.validation.validators.NotEmptyValidator;
import ru.nsu.validation.validators.StringNotEmptyValidator;
import ru.nsu.validation.arguments.ArgumentsValidationConfig;
import ru.nsu.validation.arguments.ArgumentsValidator;

public class Main {
    public static void main(String[] args) {
        // Пример: для args[0] хотим применить несколько валидаторов из конфига
        var config = ArgumentsValidationConfig.builder()
                .arg(0, new NotEmptyValidator())
                .arg(0, new StringNotEmptyValidator())
                .build();

        new ArgumentsValidator(config).validate((Object[]) args);

        System.out.println("OK: first argument is not empty");
    }
}
