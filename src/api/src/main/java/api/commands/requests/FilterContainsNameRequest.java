package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class FilterContainsNameRequest extends Request {
    private final String name;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param name Имя учебной группы
     */
    public FilterContainsNameRequest(String name) {
        super(CommandType.FILTER_CONTAINS_NAME);
        this.name = name;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя учебной группы
     */
    public String getName() {
        return this.name;
    }
}
