package core.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link CoreException}.
 *
 * @author rinat
 */
public class CoreCommandException extends CoreException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     * @param command Имя команды
     */
    public CoreCommandException(String message, String command) {
        super(String.format("ошибка выполнение %s: %s", command, message));
    }
}
