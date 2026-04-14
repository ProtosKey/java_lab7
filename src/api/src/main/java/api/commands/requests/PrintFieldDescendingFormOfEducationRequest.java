package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class PrintFieldDescendingFormOfEducationRequest extends Request {
    /**
     * Конструктор для создания новых объектов.
     */
    public PrintFieldDescendingFormOfEducationRequest() {
        super(CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION);
    }
}
