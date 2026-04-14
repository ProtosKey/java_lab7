package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientException}.
 *
 * @author rinat
 */
public class ClientBuilderException extends ClientException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientBuilderException(String message) {
        super(message);
    }
}
