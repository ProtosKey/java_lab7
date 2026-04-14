package server.commands.executors;

import api.commands.responses.UsersResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerCommandException;
import server.processor.LoginManager;

/**
 * Класс, реализующий обработку данных для команды users.
 *
 * @author rinat
 */
public class UsersExecutor extends CommandExecutor {
    private final LoginManager loginManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param loginManager Менеджер аутентификации
     * @param userLevel Уровень доступа
     */
    public UsersExecutor(LoginManager loginManager, UserLevel userLevel) {
        super(CommandType.USERS, userLevel);
        this.loginManager = loginManager;
    }

    /**
     * Метод выполнения запроса.
     *
     * @param serverRequest Запрос от пользователя
     * @return Ответ пользователю
     * @throws ServerCommandException Неверный запрос
     */
    @Override
    public Response execute(ServerRequest serverRequest) throws ServerCommandException {
        checkCommand(serverRequest);
        String message;
        boolean result;
        try {
            message = loginManager.users();
            result = true;
        } catch (ServerAuthenticationException e) {
            message = e.getMessage();
            result = false;
        }
        return new UsersResponse(message, result);
    }
}
