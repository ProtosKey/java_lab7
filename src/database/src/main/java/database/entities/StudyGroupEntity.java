package database.entities;

import java.sql.Timestamp;

/**
 * Entity-объект для учебной группы.
 *
 * @author rinat
 */
public class StudyGroupEntity {
    private int id;
    private String name;
    private Timestamp creationDate;
    private int studentsCount;
    private Long shouldBeExpelled;
    private String formOfEducation;
    private String semesterEnum;
    private String username;

    /**
     * Геттер для поля.
     *
     * @return ID
     */
    public int getId() {
        return id;
    }

    /**
     * Сеттер для поля.
     *
     * @param id ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя
     */
    public String getName() {
        return name;
    }

    /**
     * Сеттер для поля.
     *
     * @param name Имя
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Геттер для поля.
     *
     * @return Время создания
     */
    public Timestamp getCreationDate() {
        return creationDate;
    }

    /**
     * Сеттер для поля.
     *
     * @param creationDate Время создания
     */
    public void setCreationDate(Timestamp creationDate) {
        this.creationDate = creationDate;
    }

    /**
     * Геттер для поля.
     *
     * @return Количество студентов.
     */
    public int getStudentsCount() {
        return studentsCount;
    }

    /**
     * Сеттер для поля.
     *
     * @param studentsCount Количество студентов
     */
    public void setStudentsCount(int studentsCount) {
        this.studentsCount = studentsCount;
    }

    /**
     * Геттер для поля.
     *
     * @return Число отчислившихся
     */
    public Long getShouldBeExpelled() {
        return shouldBeExpelled;
    }

    /**
     * Сеттер для поля.
     *
     * @param shouldBeExpelled Число отчислившихся
     */
    public void setShouldBeExpelled(long shouldBeExpelled) {
        this.shouldBeExpelled = shouldBeExpelled;
    }

    /**
     * Геттер для поля.
     *
     * @return Форма обучения
     */
    public String getFormOfEducation() {
        return formOfEducation;
    }

    /**
     * Сеттер для поля.
     *
     * @param formOfEducation Форма обучения
     */
    public void setFormOfEducation(String formOfEducation) {
        this.formOfEducation = formOfEducation;
    }

    /**
     * Геттер для поля.
     *
     * @return Семестр
     */
    public String getSemesterEnum() {
        return semesterEnum;
    }

    /**
     * Сеттер для поля.
     *
     * @param semesterEnum Семестр
     */
    public void setSemesterEnum(String semesterEnum) {
        this.semesterEnum = semesterEnum;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя пользователя
     */
    public String getUsername() {
        return username;
    }

    /**
     * Сеттер для поля.
     *
     * @param username Имя пользователя
     */
    public void setUsername(String username) {
        this.username = username;
    }


}
