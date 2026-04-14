package server.commands.executors;

import api.commands.responses.LogoutResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerCommandException;
import server.processor.LoginManager;

/**
 * Класс, реализующий обработку данных для команды logout.
 *
 * @author rinat
 */
public class LogoutExecutor extends CommandExecutor {
    private final LoginManager loginManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param loginManager Менеджер аутентификации
     * @param userLevel Уровень доступа
     */
    public LogoutExecutor(LoginManager loginManager, UserLevel userLevel) {
        super(CommandType.LOGOUT, userLevel);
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
            message = loginManager.logout(serverRequest.address());
            result = true;
        } catch (ServerAuthenticationException e) {
            message = e.getMessage();
            result = false;
        }
        return new LogoutResponse(message, result);
    }
}
