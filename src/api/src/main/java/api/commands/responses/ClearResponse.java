package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class ClearResponse extends Response {
    private final boolean isCleared;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isCleared Очищено ли
     */
    public ClearResponse(String message, boolean isCleared) {
        super(message, CommandType.CLEAR);
        this.isCleared = isCleared;
    }

    /**
     * Геттер для поля.
     *
     * @return Очищено ли
     */
    public boolean isCleared() {
        return this.isCleared;
    }
}
