package server.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ServerException}.
 *
 * @author rinat
 */
public class ServerParserException extends ServerException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public ServerParserException(String message) {
        super(message);
    }
}
