package client.commands.handlers;

import client.commands.basic.CommandHandler;
import client.exceptions.ClientEndException;
import core.commands.CommandType;

/**
 * Класс, реализующий обработку данных для команды exit.
 *
 * @author rinat
 */
public class ExitHandler extends CommandHandler {
    /**
     * Конструктор класса.
     */
    public ExitHandler() {
        super(CommandType.EXIT);
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     * @throws ClientEndException Ошибка сети или команды
     */
    @Override
    public String execute() throws ClientEndException {
        throw new ClientEndException("Завершение работы");
    }
}
