package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class LogoutResponse extends Response {
    private final boolean isLogged;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param isLogged Вышел ли
     */
    public LogoutResponse(String message, boolean isLogged) {
        super(message, CommandType.LOGOUT, true);
        this.isLogged = isLogged;
    }

    /**
     * Геттер для поля.
     *
     * @return Вышел ли
     */
    public boolean isLogged() {
        return isLogged;
    }
}
