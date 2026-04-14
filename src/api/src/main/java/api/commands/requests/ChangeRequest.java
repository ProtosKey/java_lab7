package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class ChangeRequest extends Request {
    private final String name;
    private final int newValue;

    /**
     * Конструктор класса.
     *
     * @param name Имя
     * @param newValue Новое значение
     */
    public ChangeRequest(String name, int newValue) {
        super(CommandType.CHANGE);
        this.name = name;
        this.newValue = newValue;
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
     * @return Новое значение
     */
    public int getNewValue() {
        return newValue;
    }
}
