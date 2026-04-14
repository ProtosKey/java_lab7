package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class PrintUniqueShouldBeExpelledResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     */
    public PrintUniqueShouldBeExpelledResponse(String message) {
        super(message, CommandType.PRINT_UNIQUE_SHOULD_BE_EXPELLED);
    }
}
