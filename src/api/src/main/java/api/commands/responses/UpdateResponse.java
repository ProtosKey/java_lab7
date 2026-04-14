package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class UpdateResponse extends Response {
    /**
     * Флаг обновлен ли.
     */
    private final boolean isUpdated;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isUpdated Добавлен ли
     */
    public UpdateResponse(String message, boolean isUpdated) {
        super(message, CommandType.UPDATE);
        this.isUpdated = isUpdated;
    }

    /**
     * Геттер для поля.
     *
     * @return Обновлен ли
     */
    public boolean isUpdated() {
        return this.isUpdated;
    }
}
