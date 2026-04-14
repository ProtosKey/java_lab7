package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class RemoveByIdRequest extends Request {
    private final int id;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param id ID учебной группы
     */
    public RemoveByIdRequest(int id) {
        super(CommandType.REMOVE_BY_ID);
        this.id = id;
    }

    /**
     * Геттер для поля.
     *
     * @return ID учебной группы
     */
    public int getId() {
        return this.id;
    }
}
