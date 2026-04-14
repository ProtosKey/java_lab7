package database.mappers;

import database.entities.PersonEntity;
import java.sql.Date;
import shared.domain.Person;

/**
 * Класс для подготовки или чтения данных с базы данных.
 *
 * @author rinat
 */
public class PersonMapper implements Mapper<Person, PersonEntity> {
    /**
     * Стандартный конструктор.
     */
    public PersonMapper() {
    }

    /**
     * Подготовка данных для базы данных.
     *
     * @param person Domain объект для подготовки
     * @return Entity объект
     */
    @Override
    public PersonEntity mapToDataBase(Person person) {
        final PersonEntity personEntity = new PersonEntity();
        personEntity.setName(person.getName());
        personEntity.setBirthday(new Date(person.getBirthday().getTime()));
        personEntity.setWeight(person.getWeight());
        personEntity.setPassportId(person.getPassportId());
        return personEntity;
    }

    /**
     * Чтение данных с базы данных.
     *
     * @param personEntity Entity объект для чтения
     * @return Domain объект
     */
    @Override
    public Person mapFromDataBase(PersonEntity personEntity) {
        final Person person = new Person();
        person.setName(personEntity.getName());
        person.setBirthday(new java.util.Date(personEntity.getBirthday().getTime())); // так?
        person.setWeight(personEntity.getWeight());
        person.setPassportId(personEntity.getPassportId());
        return person;
    }
}
