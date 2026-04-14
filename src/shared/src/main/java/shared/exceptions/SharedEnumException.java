package shared.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link SharedException}.
 *
 * @author rinat
 */
public class SharedEnumException extends SharedException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public SharedEnumException(String message) {
        super(message);
    }
}
