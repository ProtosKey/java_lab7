package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class AddIfMinResponse extends Response {
    private final boolean isAdded;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isAdded Добавлен ли
     */
    public AddIfMinResponse(String message, boolean isAdded) {
        super(message, CommandType.ADD_IF_MIN);
        this.isAdded = isAdded;
    }

    /**
     * Геттер для поля.
     *
     * @return Добавлен ли
     */
    public boolean isAdded() {
        return this.isAdded;
    }
}
