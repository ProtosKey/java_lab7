package client.commands.basic;

import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import core.commands.Command;
import core.commands.CommandType;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс-обработчик ввода пользователя.
 *
 * @author rinat
 */
public abstract class CommandHandler extends Command {
    protected List<String> commandArgs = new ArrayList<>();

    /**
     * Конструктор класса.
     *
     * @param type Тип команды
     */
    public CommandHandler(CommandType type) {
        super(type);
    }

    /**
     * Сеттер для поля.
     *
     * @param commandArgs Аргументы команды
     * @return Команда
     */
    public CommandHandler setCommandArgs(List<String> commandArgs) {
        this.commandArgs = commandArgs;
        return this;
    }

    /**
     * Основной метод запуска программы.
     *
     * @return Вывода работы программы
     * @throws ClientCommandException Ошибка работы команды или ошибка сети
     * @throws ClientDataException Закончились данные
     */
    public abstract String execute() throws ClientCommandException, ClientDataException;
}
