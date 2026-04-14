package client.util;

import client.exceptions.ClientBasicException;
import client.exceptions.ClientBuilderException;
import client.exceptions.ClientDataException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import shared.domain.Coordinates;
import shared.domain.FormOfEducation;
import shared.domain.Location;
import shared.domain.Person;
import shared.domain.Semester;
import shared.domain.StudyGroup;
import shared.exceptions.SharedEnumException;
import shared.exceptions.SharedValidatorException;
import shared.loggers.Logger;
import shared.rules.CoordinatesValidator;
import shared.rules.LocationValidator;
import shared.rules.PersonValidator;
import shared.rules.StudyGroupValidator;

/**
 * Класс Builder, необходимый для создания новых объектов.
 *
 * @author rinat
 */
public class DomainBuilder {
    private final int buildSize;
    private final Logger logger;
    private final DataReader data;
    private final StudyGroupValidator studyGroupValidator = new StudyGroupValidator();
    private final CoordinatesValidator coordinatesValidator = new CoordinatesValidator();
    private final LocationValidator locationValidator = new LocationValidator();
    private final PersonValidator personValidator = new PersonValidator();

    /**
     * Конструктор класса.
     *
     * @param logger Класс для вывода логов
     * @param data Класс для чтения данных
     * @param buildSize Количество попыток
     */
    public DomainBuilder(Logger logger, DataReader data, int buildSize) {
        this.logger = logger;
        this.data = data;
        this.buildSize = buildSize;
    }

    /**
     * Интерфейс для кастомных функций.
     *
     * @param <T> Тип данных для генерации поля
     */
    @FunctionalInterface
    interface FieldBuilder<T> {
        /**
         * Кастомная функция.
         *
         * @return Результат работы функции
         * @throws SharedValidatorException Неверный формат
         * @throws ClientDataException Закончились данные
         * @throws ClientBuilderException Ошибка сборки
         * @throws SharedEnumException Неверный enum
         */
        T apply() throws SharedValidatorException, ClientDataException,
                ClientBuilderException, SharedEnumException;
    }

    /**
     * Интерфейс для кастомных функций.
     *
     * @param <T> Строка для парсинга
     * @param <R> Тип данных парсинга
     */
    @FunctionalInterface
    interface ParserFunction<T, R> {
        /**
         * Кастомная функция.
         *
         * @param value Строка для парсинга
         * @return Результат парсинга
         * @throws ParseException Ошибка парсинга
         */
        R apply(T value) throws ParseException;
    }

    private <T> T buildField(FieldBuilder<T> validate)
            throws ClientBuilderException, ClientDataException {
        for (int i = 0; i < buildSize; i++) {
            try {
                return validate.apply();
            } catch (SharedValidatorException | SharedEnumException | ClientBasicException e) {
                logger.logError(e.getMessage());
                logger.logMessage("Повторите ввод!");
            }
        }
        throw new ClientBuilderException("закончились попытки ввода");
    }

    /**
     * Сборка учебной группы.
     *
     * @return Новая учебная группа
     * @throws ClientBuilderException Не удалось собрать объект
     * @throws ClientDataException Данные закончились
     */
    public StudyGroup buildStudyGroup()
            throws ClientBuilderException, ClientDataException {
        final StudyGroup studyGroup = new StudyGroup();
        studyGroup.setName(buildField(() -> {
            logger.logMessage("Введите имя учебной группы");
            final var name =  data.readLine();
            studyGroupValidator.validateName(name);
            return name;
        }));
        studyGroup.setCoordinates(buildField(() -> {
            final Coordinates coordinates = buildCoordinates();
            studyGroupValidator.validateCoordinates(coordinates);
            return coordinates;
        }));
        studyGroup.setStudentsCount(buildField(() -> {
            logger.logMessage("Введите количество студентов");
            final Integer count = getParsed(data.readLine(), Integer::parseInt);
            studyGroupValidator.validateStudentsCount(count);
            return count;
        }));
        studyGroup.setShouldBeExpelled(buildField(() -> {
            logger.logMessage("Введите количество отчисленных");
            final Long expelled = getParsed(data.readLine(), Long::parseLong);
            studyGroupValidator.validateShouldBeExpelled(expelled);
            return expelled;
        }));
        studyGroup.setSemesterEnum(buildField(() -> {
            logger.logMessage("Выберите один из семестров");
            logger.logMessage(Semester.showAll());
            final Semester semester = Semester.fromString(data.readLine());
            studyGroupValidator.validateSemester(semester);
            return semester;
        }));
        studyGroup.setFormOfEducation(buildField(() -> {
            logger.logMessage("Выберите одну из форм обучения");
            logger.logMessage(FormOfEducation.showAll());
            final FormOfEducation formOfEducation = FormOfEducation.fromString(data.readLine());
            studyGroupValidator.validateFormOfEducation(formOfEducation);
            return formOfEducation;
        }));
        studyGroup.setGroupAdmin(buildField(() -> {
            final Person person = buildPerson();
            studyGroupValidator.validatePerson(person);
            return person;
        }));
        return studyGroup;
    }

    /**
     * Сборка локации.
     *
     * @return Новая локация
     * @throws ClientBuilderException Не удалось собрать объект
     * @throws ClientDataException Данные закончились
     */
    public Location buildLocation()
            throws ClientBuilderException, ClientDataException {
        final Location location = new Location();
        location.setXvalue(buildField(() -> {
            logger.logMessage("Введите число");
            final Float xvalue = getParsed(data.readLine(), Float::parseFloat);
            locationValidator.validateX(xvalue);
            return xvalue;
        }));
        location.setYvalue(buildField(() -> {
            logger.logMessage("Введите число");
            final Float yvalue = getParsed(data.readLine(), Float::parseFloat);
            locationValidator.validateY(yvalue);
            return yvalue;
        }));
        location.setZvalue(buildField(() -> {
            logger.logMessage("Введите число");
            final Float zvalue = getParsed(data.readLine(), Float::parseFloat);
            locationValidator.validateZ(zvalue);
            return zvalue;
        }));
        return location;
    }

    /**
     * Сборка координат.
     *
     * @return Новые координаты
     * @throws ClientBuilderException Не удалось собрать объект
     * @throws ClientDataException Данные закончились
     */
    public Coordinates buildCoordinates()
            throws ClientBuilderException, ClientDataException {
        final Coordinates coordinates = new Coordinates();
        coordinates.setXvalue(buildField(() -> {
            logger.logMessage("Введите целочисленное число");
            final Integer xvalue = getParsed(data.readLine(), Integer::parseInt);
            coordinatesValidator.validateX(xvalue);
            return xvalue;
        }));
        coordinates.setYvalue(buildField(() -> {
            logger.logMessage("Введите число");
            final Float yvalue = getParsed(data.readLine(), Float::parseFloat);
            coordinatesValidator.validateY(yvalue);
            return yvalue;
        }));
        return coordinates;
    }

    /**
     * Сборка класса человек.
     *
     * @return Новый объект класса человек
     * @throws ClientBuilderException Не удалось собрать объект
     * @throws ClientDataException Данные закончились
     */
    public Person buildPerson()
            throws ClientBuilderException, ClientDataException {
        final Person person = new Person();
        person.setName(buildField(() -> {
            logger.logMessage("Введите имя старосты");
            final String name = data.readLine();
            personValidator.validateName(name);
            person.setName(name);
            return name;
        }));
        person.setBirthday(buildField(() -> {
            logger.logMessage("Введите день рождения старосты");
            final String patter = "dd-MM-yyyy";
            final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(patter);
            logger.logMessage(String.format("Формат даты: %s", "dd-MM-yyyy"));
            final Date birthday = getParsed(data.readLine(), simpleDateFormat::parse);
            personValidator.validateBirthday(birthday);
            return birthday;
        }));
        person.setWeight(buildField(() -> {
            logger.logMessage("Введите вес старосты");
            final Integer weight = getParsed(data.readLine(), Integer::parseInt);
            personValidator.validateWeight(weight);
            return weight;
        }));
        person.setPassportId(buildField(() -> {
            logger.logMessage("Введите паспортные данные старости");
            final String passportId = data.readLine();
            personValidator.validatePassportId(passportId);
            return passportId;
        }));
        person.setLocation(buildField(() -> {
            final Location location = buildLocation();
            personValidator.validateLocation(location);
            return location;
        }));
        return person;
    }

    private <T> T getParsed(String value, ParserFunction<String, T> parse)
            throws ClientBasicException {
        try {
            return value.isEmpty() ? null : parse.apply(value);
        } catch (NumberFormatException e) {
            throw new ClientBasicException(String.format("\"%s\" должно быть числом", value));
        } catch (ParseException e) {
            throw new ClientBasicException(String.format("\"%s\" должно быть датой", value));
        }
    }
}
