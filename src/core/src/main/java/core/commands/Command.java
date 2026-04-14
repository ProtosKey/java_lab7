package core.commands;

/**
 * Базовый класс команды.
 *
 * @author rinat
 */
public abstract class Command {
    private final CommandType type;

    /**
     * Конструктор класса.
     *
     * @param type Тип команды
     */
    public Command(CommandType type) {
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
}
