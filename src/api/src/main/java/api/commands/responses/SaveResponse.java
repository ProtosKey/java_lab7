package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class SaveResponse extends Response {
    /**
     * Флаг сохранен ли.
     */
    private final boolean isSaved;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param message Сообщение
     * @param isSaved Сохранено ли в коллекции
     */
    public SaveResponse(String message, boolean isSaved) {
        super(message, CommandType.SAVE);
        this.isSaved = isSaved;
    }

    /**
     * Геттер для поля.
     *
     * @return Сохранено ли
     */
    public boolean isSaved() {
        return this.isSaved;
    }
}
