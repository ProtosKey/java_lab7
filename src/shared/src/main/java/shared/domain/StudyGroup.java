package shared.domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * StudyGroup {@link StudyGroup}.
 */
public class StudyGroup implements Comparable<StudyGroup>, Serializable {
    private Integer id;
    private String name;
    private Coordinates coordinates;
    private LocalDateTime creationDate;
    private int studentsCount;
    private Long shouldBeExpelled;
    private FormOfEducation formOfEducation;
    private Semester semesterEnum;
    private Person groupAdmin;
    private String user;

    /**
     * Конструктор класса.
     */
    public StudyGroup() {
        this.id = 1;
        this.creationDate = LocalDateTime.now();
    }

    /**
     * Геттер для поля.
     *
     * @return Имя пользователя
     */
    public String getUser() {
        return user;
    }

    /**
     * Сеттер для поля.
     *
     * @param user Новое значение
     */
    public void setUser(String user) {
        this.user = user;
    }

    /**
     * Сеттер для поля.
     *
     * @param creationDate Время создания
     */
    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Сеттер для поля.
     *
     * @param name Новое имя
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Сеттер для поля.
     *
     * @param coordinates Новые координаты
     */
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    /**
     * Сеттер для поля.
     *
     * @param studentsCount Новое количество студентов
     */
    public void setStudentsCount(int studentsCount) {
        this.studentsCount = studentsCount;
    }

    /**
     * Сеттер для поля.
     *
     * @param shouldBeExpelled Новое количество к отчислению
     */
    public void setShouldBeExpelled(Long shouldBeExpelled) {
        this.shouldBeExpelled = shouldBeExpelled;
    }

    /**
     * Сеттер для поля.
     *
     * @param formOfEducation Новая форма обучения
     */
    public void setFormOfEducation(FormOfEducation formOfEducation) {
        this.formOfEducation = formOfEducation;
    }

    /**
     * Сеттер для поля.
     *
     * @param semesterEnum Новый семестр
     */
    public void setSemesterEnum(Semester semesterEnum) {
        this.semesterEnum = semesterEnum;
    }

    /**
     * Сеттер для поля.
     *
     * @param groupAdmin Новый староста
     */
    public void setGroupAdmin(Person groupAdmin) {
        this.groupAdmin = groupAdmin;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Integer getId() {
        return id;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public String getName() {
        return name;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public int getStudentsCount() {
        return studentsCount;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Long getShouldBeExpelled() {
        return shouldBeExpelled;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public FormOfEducation getFormOfEducation() {
        return formOfEducation;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Semester getSemesterEnum() {
        return semesterEnum;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Person getGroupAdmin() {
        return groupAdmin;
    }

    /**
     * Сеттер поля id.
     *
     * @param id новое значение id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public int compareTo(StudyGroup studyGroup) {
        return this.name.compareTo(studyGroup.getName());
    }

    @Override
    public String toString() {
        return "StudyGroup{"
                + "\n\tid=" + id
                + ",\n\tname='" + name + '\''
                + ",\n\tcoordinates=" + coordinates
                + ",\n\tcreationDate=" + creationDate
                + ",\n\tstudentsCount=" + studentsCount
                + ",\n\tshouldBeExpelled=" + shouldBeExpelled
                + ",\n\tformOfEducation=" + formOfEducation
                + ",\n\tsemesterEnum=" + semesterEnum
                + ",\n\tgroupAdmin=" + groupAdmin
                + ",\n\tuser=" + user
                + "\n}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final StudyGroup that = (StudyGroup) o;
        return studentsCount == that.studentsCount
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(coordinates, that.coordinates)
                && Objects.equals(creationDate, that.creationDate)
                && Objects.equals(shouldBeExpelled, that.shouldBeExpelled)
                && formOfEducation == that.formOfEducation && semesterEnum == that.semesterEnum
                && Objects.equals(groupAdmin, that.groupAdmin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, coordinates, creationDate, studentsCount,
                shouldBeExpelled, formOfEducation, semesterEnum, groupAdmin);
    }
}
