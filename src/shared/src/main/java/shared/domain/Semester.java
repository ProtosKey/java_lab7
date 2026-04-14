package shared.domain;

import java.io.Serializable;
import java.util.Arrays;
import shared.exceptions.SharedEnumException;

/**
 * Класс-enum Semester {@link Semester}.
 */
public enum Semester implements Serializable {
    SECOND("Второй семестр"),
    THIRD("Третий семестр"),
    FOURTH("Четвертый"),
    SIXTH("Шестой семестр");
    private final String name;

    /**
     * Конструктор класс, отвечающий за создание экземпляра класса Semester.
     *
     * @param name имя (описание)
     */
    Semester(String name) {
        this.name = name;
    }

    /**
     * Метод для получения значения enum из строки.
     *
     * @param token Строка для сравнения
     * @return Соответствующее значение
     * @throws SharedEnumException Не найдено нужное значение
     */
    public static Semester fromString(String token) throws SharedEnumException {
        try {
            return Semester.valueOf(token.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            try {
                final int number = Integer.parseInt(token.trim());
                if (number >= 1 && number <= Semester.values().length) {
                    return Semester.values()[number - 1];
                }
                throw new SharedEnumException("неверный номер семестра");
            } catch (NumberFormatException e1) {
                throw new SharedEnumException(String.format("семестр \"%s\" не найден",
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
        Arrays.stream(Semester.values()).forEach(value -> {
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
     * Метод getter, отвечающий за возвращающий значение поля имени (описания).
     *
     * @return значение поля имени (описания)
     */
    public String getName() {
        return name;
    }
}
