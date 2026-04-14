package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class RemoveByIdResponse extends Response {
    /**
     * Флаг удалено ли.
     */
    private final boolean isRemoved;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isRemoved Удален ли элемент
     */
    public RemoveByIdResponse(String message, boolean isRemoved) {
        super(message, CommandType.REMOVE_BY_ID);
        this.isRemoved = isRemoved;
    }

    /**
     * Геттер для поля.
     *
     * @return Удалена ли учебная группа
     */
    public boolean isRemoved() {
        return this.isRemoved;
    }
}
