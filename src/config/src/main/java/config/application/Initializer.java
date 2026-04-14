package config.application;

import config.exception.ConfigException;

/**
 * Интерфейс класса-инициализатора приложения.
 *
 * @author rinat
 */
public interface Initializer {
    /**
     * Метод для инициализации программы.
     *
     * @throws ConfigException Ошибка инициализации
     */
    void init() throws ConfigException;
}
