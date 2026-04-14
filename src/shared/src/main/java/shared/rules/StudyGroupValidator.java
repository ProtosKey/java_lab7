package shared.rules;

import java.time.LocalDateTime;
import shared.domain.Coordinates;
import shared.domain.FormOfEducation;
import shared.domain.Person;
import shared.domain.Semester;
import shared.domain.StudyGroup;
import shared.exceptions.SharedValidatorException;

/**
 * Класс-проверка класса учебная группа {@link StudyGroup}.
 *
 * @author rinat
 */
public class StudyGroupValidator implements Validator<StudyGroup> {
    private static final Validator<Coordinates> COORDINATES_VALIDATOR = new CoordinatesValidator();
    private static final Validator<Person> PERSON_VALIDATOR = new PersonValidator();

    /**
     * Метод для проверки всего класса.
     *
     * @param studyGroup Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    @Override
    public void validate(StudyGroup studyGroup) throws SharedValidatorException {
        validateStudyGroup(studyGroup);
        validateId(studyGroup.getId());
        validateName(studyGroup.getName());
        validateCoordinates(studyGroup.getCoordinates());
        validateCreationDate(studyGroup.getCreationDate());
        validateStudentsCount(studyGroup.getStudentsCount());
        validateShouldBeExpelled(studyGroup.getShouldBeExpelled());
        validateFormOfEducation(studyGroup.getFormOfEducation());
        validateSemester(studyGroup.getSemesterEnum());
        validatePerson(studyGroup.getGroupAdmin());
    }

    /**
     * Проверка состояния объекта.
     *
     * @param studyGroup Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateStudyGroup(StudyGroup studyGroup) throws SharedValidatorException {
        if (studyGroup == null) {
            throw new SharedValidatorException("невозможно проверить null");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param id Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateId(Integer id) throws SharedValidatorException {
        if (id == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        if (id <= 0) {
            throw new SharedValidatorException("id должен быть положительным");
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
            throw new SharedValidatorException("поле не может быть null");
        }
        if (name.isEmpty()) {
            throw new SharedValidatorException("имя не может быть пустым");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param coordinates Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateCoordinates(Coordinates coordinates) throws SharedValidatorException {
        if (coordinates == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        COORDINATES_VALIDATOR.validate(coordinates);
    }

    /**
     * Метод для проверки поля.
     *
     * @param creationDate Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateCreationDate(LocalDateTime creationDate) throws SharedValidatorException {
        if (creationDate == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        if (creationDate.isAfter(LocalDateTime.now())) {
            throw new SharedValidatorException("дата создания не может быть в будущем");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param studentsCount Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateStudentsCount(Integer studentsCount) throws SharedValidatorException {
        if (studentsCount == null) {
            throw new SharedValidatorException("поле не может быть пустым");
        }
        if (studentsCount <= 0) {
            throw new SharedValidatorException("значение должно быть положительным");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param shouldBeExpelled Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateShouldBeExpelled(Long shouldBeExpelled) throws SharedValidatorException {
        if (shouldBeExpelled != null && shouldBeExpelled <= 0) {
            throw new SharedValidatorException("значение должно быть положительным или пустым");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param form Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateFormOfEducation(FormOfEducation form) throws SharedValidatorException {
        if (form == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param semester Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validateSemester(Semester semester) throws SharedValidatorException {
        if (semester == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
    }

    /**
     * Метод для проверки поля.
     *
     * @param groupAdmin Для проверки
     * @throws SharedValidatorException Найдены ошибки
     */
    public void validatePerson(Person groupAdmin) throws SharedValidatorException {
        if (groupAdmin == null) {
            throw new SharedValidatorException("поле не может быть null");
        }
        PERSON_VALIDATOR.validate(groupAdmin);
    }
}
