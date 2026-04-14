package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class InfoResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     */
    public InfoResponse(String message) {
        super(message, CommandType.INFO);
    }
}
