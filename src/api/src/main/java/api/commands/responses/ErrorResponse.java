package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class ErrorResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param type Тип команды
     */
    public ErrorResponse(String message, CommandType type) {
        super(message, type, false);
    }
}
