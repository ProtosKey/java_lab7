package shared.rules;

import shared.domain.Location;
import shared.exceptions.SharedValidatorException;

/**
 * Класс-проверка класса локация {@link Location}.
 *
 * @author rinat
 */
public class LocationValidator implements Validator<Location> {
    /**
     * Метод для проверки всего класса.
     *
     * @param location Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    @Override
    public void validate(Location location) throws SharedValidatorException {
        validateLocation(location);
        validateX(location.getXvalue());
        validateY(location.getYvalue());
        validateZ(location.getZvalue());
    }

    /**
     * Проверка состояния объекта.
     *
     * @param location Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateLocation(Location location) throws SharedValidatorException {
        if (location == null) {
            throw new SharedValidatorException("невозможно проверить null");
        }
    }

    /**
     * Проверка состояния объекта.
     *
     * @param x Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateX(Float x) throws SharedValidatorException {
        if (x == null) {
            throw new SharedValidatorException("поле не может быть пустым");
        }
    }

    /**
     * Проверка состояния объекта.
     *
     * @param y Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateY(Float y) throws SharedValidatorException {
        if (y == null) {
            throw new SharedValidatorException("поле не может быть пустым");
        }
    }

    /**
     * Проверка состояния объекта.
     *
     * @param z Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateZ(Float z) throws SharedValidatorException {
        if (z == null) {
            throw new SharedValidatorException("поле не может быть пустым");
        }
    }
}
