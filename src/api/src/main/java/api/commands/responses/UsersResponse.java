package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class UsersResponse extends Response {
    private final boolean result;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param result Успех
     */
    public UsersResponse(String message, boolean result) {
        super(message, CommandType.USERS, true);
        this.result = result;
    }

    /**
     * Геттер для поля.
     *
     * @return Успех 
     */
    public boolean isResult() {
        return result;
    }
}
