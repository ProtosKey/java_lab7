package config.application;

import config.exception.ConfigException;

/**
 * Интерфейс для создания конфиг-объекта из аргументов программы.
 *
 * @author rinat
 */
public interface Extractor {
    /**
     * Метод для создания конфиг-объекта.
     *
     * @param args Аргументы программы
     * @return Конфиг-объект
     * @throws ConfigException Неверный формат аргументов
     */
    Config extract(String[] args) throws ConfigException;
}
