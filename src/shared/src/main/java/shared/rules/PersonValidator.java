package shared.rules;

import java.util.Date;
import shared.domain.Location;
import shared.domain.Person;
import shared.exceptions.SharedValidatorException;

/**
 * Класс-проверка класса человек {@link Person}.
 *
 * @author rinat
 */
public class PersonValidator implements Validator<Person> {
    private static final Validator<Location> LOCATION_VALIDATOR = new LocationValidator();
    private static final int MAX_LEN_PASSPORT = 27;

    /**
     * Метод для проверки всего класса.
     *
     * @param person Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    @Override
    public void validate(Person person) throws SharedValidatorException {
        validatePerson(person);
        validateName(person.getName());
        validateBirthday(person.getBirthday());
        validateWeight(person.getWeight());
        validatePassportId(person.getPassportId());
        validateLocation(person.getLocation());
    }

    /**
     * Проверка состояния объекта.
     *
     * @param person Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validatePerson(Person person) throws SharedValidatorException {
        if (person == null) {
            throw new SharedValidatorException("невозможно проверить null");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param name Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateName(String name) throws SharedValidatorException {
        if (name == null) {
            throw new SharedValidatorException("имя не может быть null");
        }
        if (name.isEmpty()) {
            throw new SharedValidatorException("имя не может быть пустым");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param birthday Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateBirthday(Date birthday) throws SharedValidatorException {
        if (birthday == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        if (birthday.after(new Date())) {
            throw new SharedValidatorException("дата рождения не может быть в будущем");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param weight Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateWeight(Integer weight) throws SharedValidatorException {
        if (weight == null) {
            throw new SharedValidatorException("вес не может быть пустым");
        }
        if (weight <= 0) {
            throw new SharedValidatorException("вес не может быть неположительным");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param passportId Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validatePassportId(String passportId) throws SharedValidatorException {
        if (passportId != null && passportId.length() > MAX_LEN_PASSPORT) {
            throw new SharedValidatorException("максимальная длина строки "
                    + MAX_LEN_PASSPORT + " символов");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param location Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateLocation(Location location) throws SharedValidatorException {
        if (location == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        LOCATION_VALIDATOR.validate(location);
    }
}
