package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class SaveRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public SaveRequest() {
        super(CommandType.SAVE);
    }
}
