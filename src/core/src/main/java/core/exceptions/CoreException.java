package core.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class CoreException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public CoreException(String message) {
        super(message);
    }
}
