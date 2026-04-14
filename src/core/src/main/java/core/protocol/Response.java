package core.protocol;

import core.commands.CommandType;
import java.io.Serializable;

/**
 * Результат выполнения команды.
 *
 * @author rinat
 */
public abstract class Response implements Serializable {
    private final String response;
    private final boolean isExecuted;
    private final CommandType type;

    /**
     * Конструктор класса.
     *
     * @param response Результат выполнения
     */
    public Response(String response, CommandType type) {
        this.response = response;
        this.isExecuted = true;
        this.type = type;
    }

    /**
     * Конструктор класса.
     *
     * @param response Результат выполнения
     * @param isExecuted Успешность выполнения
     */
    public Response(String response, CommandType type, boolean isExecuted) {
        this.response = response;
        this.isExecuted = isExecuted;
        this.type = type;
    }

    /**
     * Геттер для поля.
     *
     * @return Тип команды
     */
    public CommandType getType() {
        return type;
    }

    /**
     * Геттер для поля.
     *
     * @return Результат выполнения
     */
    public String getResponse() {
        return response;
    }

    /**
     * Геттер для поля.
     *
     * @return Успешность выполнения
     */
    public boolean isExecuted() {
        return isExecuted;
    }
}
