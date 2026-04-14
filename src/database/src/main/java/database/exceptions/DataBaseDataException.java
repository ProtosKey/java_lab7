package database.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link DataBaseException}.
 *
 * @author rinat
 */
public class DataBaseDataException extends DataBaseException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public DataBaseDataException(String message) {
        super(message);
    }
}
