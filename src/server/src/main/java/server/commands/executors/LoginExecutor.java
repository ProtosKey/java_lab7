package server.commands.executors;

import api.commands.requests.LoginRequest;
import api.commands.responses.LoginResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerCommandException;
import server.processor.LoginManager;

/**
 * Класс выполнения запросов команды login.
 *
 * @author rinat
 */
public class LoginExecutor extends CommandExecutor {
    private final LoginManager loginManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param loginManager Менеджер аутентификации
     * @param userLevel Уровень доступа
     */
    public LoginExecutor(LoginManager loginManager, UserLevel userLevel) {
        super(CommandType.LOGIN, userLevel);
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
        final LoginRequest loginRequest = (LoginRequest) serverRequest.request();
        String message;
        boolean result;
        try {
            message = loginManager.login(serverRequest.address(), loginRequest.getUsername(),
                    loginRequest.getPassword());
            result = true;
        } catch (ServerAuthenticationException e) {
            message = e.getMessage();
            result = false;
        }
        return new LoginResponse(message, result);
    }
}
