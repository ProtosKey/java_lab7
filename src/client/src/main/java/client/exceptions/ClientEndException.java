package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientCommandException}.
 *
 * @author rinat
 */
public class ClientEndException extends ClientCommandException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientEndException(String message) {
        super(message);
    }
}
