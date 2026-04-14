package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class RemoveLowerResponse extends Response {
    /**
     * Флаг удалено ли.
     */
    private final boolean isRemoved;

    /**
     * Конструктор для создания новых объектов класса.
     *
     * @param message Сообщение
     * @param isRemoved Добавлен ли
     */
    public RemoveLowerResponse(String message, boolean isRemoved) {
        super(message, CommandType.REMOVE_LOWER);
        this.isRemoved = isRemoved;
    }

    /**
     * Геттер для поля.
     *
     * @return Флаг удалено ли
     */
    public boolean isRemoved() {
        return this.isRemoved;
    }
}
