package shared.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class SharedException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public SharedException(String message) {
        super(message);
    }
}
