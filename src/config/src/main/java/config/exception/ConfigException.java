package config.exception;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class ConfigException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ConfigException(String message) {
        super(message);
    }
}
