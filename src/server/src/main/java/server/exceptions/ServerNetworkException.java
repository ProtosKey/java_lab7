package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ServerException}.
 *
 * @author rinat
 */
public class ServerNetworkException extends ServerException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerNetworkException(String message) {
        super(message);
    }
}
