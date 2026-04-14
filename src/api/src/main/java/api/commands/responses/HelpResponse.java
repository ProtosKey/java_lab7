package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class HelpResponse extends Response {
    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     */
    public HelpResponse(String message) {
        super(message, CommandType.HELP, true);
    }
}
