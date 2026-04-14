package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class ClearRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public ClearRequest() {
        super(CommandType.CLEAR);
    }
}
