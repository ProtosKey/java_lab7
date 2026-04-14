package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientException}.
 *
 * @author rinat
 */
public class ClientNetworkException extends ClientException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientNetworkException(String message) {
        super(message);
    }
}
