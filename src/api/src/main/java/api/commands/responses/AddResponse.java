package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class AddResponse extends Response {
    private final boolean isAdded;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isAdded Добавлен ли
     */
    public AddResponse(String message, boolean isAdded) {
        super(message, CommandType.ADD);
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
