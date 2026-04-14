package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class CheckIdRequest extends Request {
    private final int id;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param id ID для проверки
     */
    public CheckIdRequest(int id) {
        super(CommandType.CHECK_ID);
        this.id = id;
    }

    /**
     * Геттер для поля.
     *
     * @return ID для проверки
     */
    public int getId() {
        return id;
    }
}
