package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class InfoRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public InfoRequest() {
        super(CommandType.INFO);
    }
}
