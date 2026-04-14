package shared.domain;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * Person {@link Person}.
 */
public class Person implements Serializable {
    private String name;
    private Date birthday;
    private int weight;
    private String passportId;
    private Location location;

    /**
     * Стандартный конструктор.
     */
    public Person() {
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
     * @param birthday Новый день рождения
     */
    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    /**
     * Сеттер для поля.
     *
     * @param weight Новый вес
     */
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Сеттер для поля.
     *
     * @param passportId Новые паспортные данные
     */
    public void setPassportId(String passportId) {
        if (passportId == null || !passportId.isEmpty()) {
            this.passportId = passportId;
        }
    }

    /**
     * Сеттер для поля.
     *
     * @param location Новая локация
     */
    public void setLocation(Location location) {
        this.location = location;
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
    public Date getBirthday() {
        return birthday;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public int getWeight() {
        return weight;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public String getPassportId() {
        return passportId;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Location getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Person{"
                + "\n\t\tname='" + name + '\''
                + ",\n\t\tbirthday=" + birthday
                + ",\n\t\tweight=" + weight
                + ",\n\t\tpassportID='" + passportId + '\''
                + ",\n\t\tlocation=" + location
                + "\n\t}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final Person person = (Person) o;
        return weight == person.weight
                && Objects.equals(name, person.name)
                && Objects.equals(birthday, person.birthday)
                && Objects.equals(passportId, person.passportId)
                && Objects.equals(location, person.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, birthday, weight, passportId, location);
    }
}
