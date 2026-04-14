package shared.domain;

import java.io.Serializable;
import java.util.Arrays;
import shared.exceptions.SharedEnumException;

/**
 * FormOfEducation {@link FormOfEducation}.
 */
public enum FormOfEducation implements Serializable {
    DISTANCE_EDUCATION("Заочное обучение"),
    FULL_TIME_EDUCATION("Очное обучение"),
    EVENING_CLASSES("Очно-заочное обучение");
    private final String name;

    /**
     * Конструктор класса.
     *
     * @param name Название вида обучения
     */
    FormOfEducation(String name) {
        this.name = name;
    }

    /**
     * Метод для получения значения enum из строки.
     *
     * @param token Строка для сравнения
     * @return Соответствующее значение
     * @throws SharedEnumException Не найдено нужное значение
     */
    public static FormOfEducation fromString(String token) throws SharedEnumException {
        try {
            return FormOfEducation.valueOf(token.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            try {
                final int number = Integer.parseInt(token.trim());
                if (number >= 1 && number <= FormOfEducation.values().length) {
                    return FormOfEducation.values()[number - 1];
                }
                throw new SharedEnumException("неверный номер формы обучения");
            } catch (NumberFormatException e1) {
                throw new SharedEnumException(String.format("форма обучения \"%s\" не найдена",
                        token));
            }
        }
    }

    /**
     * Вывести все значения.
     *
     * @return Все значения
     */
    public static String showAll() {
        final var ref = new Object() {
            final StringBuilder result = new StringBuilder();
            boolean first = true;
            int counter = 1;
        };
        Arrays.stream(FormOfEducation.values()).forEach(value -> {
            if (ref.first) {
                ref.first = false;
            } else {
                ref.result.append("\n");
            }
            ref.result.append(String.format("%d) %s", ref.counter++, value));
        });
        return ref.result.toString();
    }

    /**
     * Геттер для поля.
     *
     * @return Название вида обучения
     */
    public String getName() {
        return name;
    }
}
