package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class LoginResponse extends Response {
    private final boolean isLogged;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param isLogged Зашел ли
     */
    public LoginResponse(String message, boolean isLogged) {
        super(message, CommandType.LOGIN, true);
        this.isLogged = isLogged;
    }

    /**
     * Геттер для поля.
     *
     * @return Зашел ли
     */
    public boolean isLogged() {
        return isLogged;
    }
}
