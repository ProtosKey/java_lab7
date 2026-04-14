package shared.rules;

import shared.domain.Coordinates;
import shared.exceptions.SharedValidatorException;

/**
 * Класс-проверка класса координаты {@link Coordinates}.
 *
 * @author rinat
 */
public class CoordinatesValidator implements Validator<Coordinates> {
    private static final float MAX_Y_VALUE = 96;

    /**
     * Метод для проверки всего класса.
     *
     * @param coordinates Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    @Override
    public void validate(Coordinates coordinates) throws SharedValidatorException {
        validateCoordinates(coordinates);
        validateX(coordinates.getXvalue());
        validateY(coordinates.getYvalue());
    }

    /**
     * Проверка состояния объекта.
     *
     * @param coordinates Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateCoordinates(Coordinates coordinates) throws SharedValidatorException {
        if (coordinates == null) {
            throw new SharedValidatorException("невозможно проверить null");
        }
    }

    /**
     * Проверка состояния объекта.
     *
     * @param xvalue Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateX(Integer xvalue) throws SharedValidatorException {
        if (xvalue == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
    }

    /**
     * Проверка состояния объекта.
     *
     * @param yvalue Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateY(Float yvalue) throws SharedValidatorException {
        if (yvalue == null) {
            throw new SharedValidatorException("поле не может быть пустым");
        }
        if (yvalue > MAX_Y_VALUE) {
            throw new SharedValidatorException("максимальное значение поля: " + MAX_Y_VALUE);
        }
    }
}
