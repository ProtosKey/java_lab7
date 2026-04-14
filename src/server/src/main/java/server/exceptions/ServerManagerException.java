package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ServerException}.
 *
 * @author rinat
 */
public class ServerManagerException extends ServerException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerManagerException(String message) {
        super(message);
    }
}
