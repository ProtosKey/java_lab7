package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class PrintFieldDescendingFormOfEducationResponse extends Response {
    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     */
    public PrintFieldDescendingFormOfEducationResponse(String message) {
        super(message, CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION);
    }
}
