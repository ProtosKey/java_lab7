package database.mappers;

import database.exceptions.DataBaseDataException;

/**
 * Интерфейс для подготовки или чтения данных с базы данных.
 *
 * @author rinat
 * @param <T> Domain объект
 * @param <R> Entity объект
 */
public interface Mapper<T, R> {
    /**
     * Подготовка к базе данных.
     *
     * @param t Domain объект для подготовки
     * @return Entity объект
     */
    R mapToDataBase(T t);

    /**
     * Чтения данных с базы данных.
     *
     * @param r Entity объект для чтения
     * @return Domain объект
     * @throws DataBaseDataException Неверный формат данных в БД
     */
    T mapFromDataBase(R r) throws DataBaseDataException;
}
