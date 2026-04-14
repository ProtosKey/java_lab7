package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientBuilderException}.
 *
 * @author rinat
 */
public class ClientBasicException extends ClientBuilderException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientBasicException(String message) {
        super(message);
    }
}
