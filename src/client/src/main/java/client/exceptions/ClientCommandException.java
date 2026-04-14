package client.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link ClientException}.
 *
 * @author rinat
 */
public class ClientCommandException extends ClientException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     */
    public ClientCommandException(String message) {
        super(message);
    }

    /**
     * Конструктор класса.
     *
     * @param message Сообщение об ошибке
     * @param command Имя команды
     */
    public ClientCommandException(String message, String command) {
        super(String.format("ошибка выполнения команды %s: %s", command, message));
    }
}
