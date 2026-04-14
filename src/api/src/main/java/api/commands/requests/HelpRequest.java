package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class HelpRequest extends Request {
    /**
     * Конструктор класса.
     */
    public HelpRequest() {
        super(CommandType.HELP);
    }
}
