package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientException}.
 *
 * @author rinat
 */
public class ClientDataException extends ClientException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientDataException(String message) {
        super(message);
    }
}
