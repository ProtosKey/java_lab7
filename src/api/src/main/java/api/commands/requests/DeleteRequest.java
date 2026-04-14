package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class DeleteRequest extends Request {
    private final String name;

    /**
     * Конструктор класса.
     *
     * @param name Имя
     */
    public DeleteRequest(String name) {
        super(CommandType.DELETE);
        this.name = name;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя
     */
    public String getName() {
        return name;
    }
}
