package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class LoginRequest extends Request {
    private final String username;
    private final String password;

    /**
     * Конструктор класса.
     *
     * @param username Имя
     * @param password Пароль
     */
    public LoginRequest(String username, String password) {
        super(CommandType.LOGIN);
        this.username = username;
        this.password = password;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя
     */
    public String getUsername() {
        return username;
    }

    /**
     * Геттер для поля.
     *
     * @return Пароль
     */
    public String getPassword() {
        return password;
    }
}
