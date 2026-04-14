package database.entities;

import java.sql.Date;

/**
 * Entity-объект для человека.
 *
 * @author rinat
 */
public class PersonEntity {
    private String name;
    private Date birthday;
    private int weight;
    private String passportId;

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
     * @return ДР
     */
    public Date getBirthday() {
        return birthday;
    }

    /**
     * Сеттер для поля.
     *
     * @param birthday ДР
     */
    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    /**
     * Геттер для поля.
     *
     * @return Вес
     */
    public int getWeight() {
        return weight;
    }

    /**
     * Сеттер для поля.
     *
     * @param weight Вес
     */
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Геттер для поля.
     *
     * @return Паспорт
     */
    public String getPassportId() {
        return passportId;
    }

    /**
     * Сеттер для поля.
     *
     * @param passportId Паспорт
     */
    public void setPassportId(String passportId) {
        this.passportId = passportId;
    }
}
