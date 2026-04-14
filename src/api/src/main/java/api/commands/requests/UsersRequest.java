package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class UsersRequest extends Request {
    /**
     * Конструктор класса.
     */
    public UsersRequest() {
        super(CommandType.USERS);
    }
}
