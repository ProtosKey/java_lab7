package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class NoSuchCommandResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param type Тип команды
     */
    public NoSuchCommandResponse(CommandType type) {
        super("такой команды не существует", type, false);
    }
}
