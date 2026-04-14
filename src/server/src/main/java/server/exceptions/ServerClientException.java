package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ServerException}.
 *
 * @author rinat
 */
public class ServerClientException extends ServerException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerClientException(String message) {
        super(message);
    }
}
