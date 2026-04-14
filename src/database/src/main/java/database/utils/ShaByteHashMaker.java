package database.utils;

import database.exceptions.DataBaseDataException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Класс для преобразования в хеш.
 *
 * @author rinat
 */
public class ShaByteHashMaker implements HashMaker {
    /**
     * Метод для преобразования.
     *
     * @param password Данные для преобразования
     * @return Хэш
     * @throws DataBaseDataException Не удалось
     */
    public byte[] makeHash(String password) throws DataBaseDataException {
        try {
            final MessageDigest digest = MessageDigest.getInstance("SHA-512");
            return digest.digest(password.getBytes());
        } catch (NoSuchAlgorithmException e) {
            throw new DataBaseDataException("данный алгоритм не поддерживается");
        }
    }
}
