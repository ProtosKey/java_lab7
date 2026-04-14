package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class CheckIdResponse extends Response {
    private final boolean success;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param success Найден ли
     */
    public CheckIdResponse(String message, boolean success) {
        super(message, CommandType.CHECK_ID);
        this.success = success;
    }

    /**
     * Геттер для поля.
     *
     * @return Найден ли
     */
    public boolean isSuccess() {
        return success;
    }
}
