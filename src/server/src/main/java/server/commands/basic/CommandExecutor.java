package server.commands.basic;

import core.commands.Command;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;
import database.utils.UserLevel;
import server.exceptions.ServerCommandException;

/**
 * Класс команда.
 *
 * @author rinat
 */
public abstract class CommandExecutor extends Command {
    private final UserLevel userLevel;

    /**
     * Конструктор класса.
     *
     * @param type Тип команды
     * @param userLevel Уровень доступа
     */
    public CommandExecutor(CommandType type, UserLevel userLevel) {
        super(type);
        this.userLevel = userLevel;
    }

    /**
     * Геттер для поля.
     *
     * @return Уровень доступа
     */
    public UserLevel getUserLevel() {
        return userLevel;
    }

    /**
     * Метод для проверки команды.
     *
     * @param serverRequest Запрос от пользователя
     * @throws ServerCommandException Не удалось
     */
    protected void checkCommand(ServerRequest serverRequest) throws ServerCommandException {
        if (!serverRequest.userLevel().isEnough(getUserLevel())) {
            throw new ServerCommandException("недостаточно прав");
        }
        final Request request = serverRequest.request();
        if (!request.getType().equals(getType())) {
            throw new ServerCommandException("неизвестный запрос");
        }
    }

    /**
     * Метод исполнения команды.
     *
     * @param serverRequest Запрос на выполнение команды
     * @return Вывод команды
     * @throws ServerCommandException Ошибка исполнения команды
     */
    public abstract Response execute(ServerRequest serverRequest) throws ServerCommandException;
}
