package shared.loggers;

/**
 * Интерфейс для сохранения логов.
 *
 * @author rinat
 */
public interface Logger {
    /**
     * Метод для сохранения лога сообщения.
     *
     * @param message Сообщение
     */
    void logMessage(String message);

    /**
     * Метод для сохранения лога ошибки.
     *
     * @param message Сообщение ошибки
     */
    void logError(String message);
}
