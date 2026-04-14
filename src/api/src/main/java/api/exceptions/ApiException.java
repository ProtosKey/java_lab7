package api.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class ApiException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ApiException(String message) {
        super(message);
    }
}
