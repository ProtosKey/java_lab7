package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class ShowResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     */
    public ShowResponse(String message) {
        super(message, CommandType.SHOW);
    }
}
