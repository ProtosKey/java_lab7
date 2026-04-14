package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class FilterContainsNameResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     */
    public FilterContainsNameResponse(String message) {
        super(message, CommandType.FILTER_CONTAINS_NAME);
    }
}
