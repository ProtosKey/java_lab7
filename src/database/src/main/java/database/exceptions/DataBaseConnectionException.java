package database.exceptions;

/**
 * Проверяемое исключение, расширяющее класс {@link DataBaseException}.
 *
 * @author rinat
 */
public class DataBaseConnectionException extends DataBaseException {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение ошибки
     */
    public DataBaseConnectionException(String message) {
        super(message);
    }
}
