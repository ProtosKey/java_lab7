package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class RegisterRequest extends Request {
    private final String name;
    private final String password;

    /**
     * Конструктор класса.
     *
     * @param name Имя
     * @param password Пароль
     */
    public RegisterRequest(String name, String password) {
        super(CommandType.REGISTER);
        this.name = name;
        this.password = password;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя
     */
    public String getName() {
        return name;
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
