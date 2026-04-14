package api.commands.responses;

import core.commands.CommandType;
import core.protocol.Response;

/**
 * Ответ выполнения команды.
 *
 * @author rinat
 */
public class RegisterResponse extends Response {
    private final boolean isRegistered;

    /**
     * Конструктор класса.
     *
     * @param message Сообщение
     * @param isRegistered Зареган ли
     */
    public RegisterResponse(String message, boolean isRegistered) {
        super(message, CommandType.REGISTER, true);
        this.isRegistered = isRegistered;
    }

    /**
     * Геттер для поля.
     *
     * @return Зареган ли
     */
    public boolean isRegistered() {
        return isRegistered;
    }
}
