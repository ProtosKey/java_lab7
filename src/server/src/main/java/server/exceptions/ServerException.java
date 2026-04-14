package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class ServerException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerException(String message) {
        super(message);
    }
}
