package database.utils;

import database.exceptions.DataBaseDataException;

/**
 * Интерфейс для создания хэш.
 *
 * @author rinat
 */
public interface HashMaker {
    /**
     * Метод для преобразования в хэш.
     *
     * @param data Данные для преобразования
     * @return Хэш
     * @throws DataBaseDataException Не удалось
     */
    byte[] makeHash(String data) throws DataBaseDataException;
}
