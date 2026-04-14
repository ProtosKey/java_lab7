package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class DeleteResponse extends Response {
    private final boolean isDeleted;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param isDeleted Удалено ли
     */
    public DeleteResponse(String message, boolean isDeleted) {
        super(message, CommandType.DELETE, true);
        this.isDeleted = isDeleted;
    }

    /**
     * Геттер для поля.
     *
     * @return Удалено ли
     */
    public boolean isDeleted() {
        return isDeleted;
    }
}
