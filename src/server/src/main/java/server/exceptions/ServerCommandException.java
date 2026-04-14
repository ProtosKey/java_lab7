package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ServerException}.
 *
 * @author rinat
 */
public class ServerCommandException extends ServerException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerCommandException(String message) {
        super(message);
    }
}
