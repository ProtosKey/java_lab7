package api.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ApiException}.
 *
 * @author rinat
 */
public class ApiPacketException extends ApiException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ApiPacketException(String message) {
        super(message);
    }
}
