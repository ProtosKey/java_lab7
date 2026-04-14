package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class RemoveLowerRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public RemoveLowerRequest() {
        super(CommandType.REMOVE_LOWER);
    }
}
