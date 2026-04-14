package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class ShowRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public ShowRequest() {
        super(CommandType.SHOW);
    }
}
