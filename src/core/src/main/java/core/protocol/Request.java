package core.protocol;

import core.commands.CommandType;
import java.io.Serializable;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public abstract class Request implements Serializable {
    private final CommandType type;

    /**
     * Конструктор класса.
     *
     * @param type Имя команды на выполнение
     */
    public Request(CommandType type) {
        this.type = type;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя команды на выполнение
     */
    public CommandType getType() {
        return this.type;
    }
}
