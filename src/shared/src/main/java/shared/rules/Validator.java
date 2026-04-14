package shared.rules;

import shared.exceptions.SharedValidatorException;

/**
 * Интерфейс для проверки данных.
 *
 * @param <T> Тип данных
 * @author rinat
 */
public interface Validator<T> {
    /**
     * Основной метод для проверки класса.
     *
     * @param t Объект класса для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    void validate(T t) throws SharedValidatorException;
}
