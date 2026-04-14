package shared.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link SharedException}.
 *
 * @author rinat
 */
public class SharedValidatorException extends SharedException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public SharedValidatorException(String message) {
        super(message);
    }
}
