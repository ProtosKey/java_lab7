package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class ChangeResponse extends Response {
    private final boolean isChanged;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param isChanged Изменено ли
     */
    public ChangeResponse(String message, boolean isChanged) {
        super(message, CommandType.CHANGE, true);
        this.isChanged = isChanged;
    }

    /**
     * Геттер для поля.
     *
     * @return Изменено ли
     */
    public boolean isChanged() {
        return isChanged;
    }
}
