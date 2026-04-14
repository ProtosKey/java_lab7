package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link Exception}.
 *
 * @author rinat
 */
public class ClientException extends Exception {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientException(String message) {
        super(message);
    }
}
