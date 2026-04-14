package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientDataException}.
 *
 * @author rinat
 */
public class ClientNoDataException extends ClientDataException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientNoDataException(String message) {
        super(message);
    }
}
