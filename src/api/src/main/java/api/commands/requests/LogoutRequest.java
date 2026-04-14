package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class LogoutRequest extends Request {
    /**
     * Конструктор класса.
     */
    public LogoutRequest() {
        super(CommandType.LOGOUT);
    }
}
