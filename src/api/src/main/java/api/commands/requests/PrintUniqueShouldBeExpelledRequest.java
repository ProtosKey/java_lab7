package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class PrintUniqueShouldBeExpelledRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public PrintUniqueShouldBeExpelledRequest() {
        super(CommandType.PRINT_UNIQUE_SHOULD_BE_EXPELLED);
    }
}
