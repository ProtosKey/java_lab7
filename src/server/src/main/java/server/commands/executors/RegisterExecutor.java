package server.commands.executors;

import api.commands.requests.RegisterRequest;
import api.commands.responses.RegisterResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerCommandException;
import server.processor.LoginManager;

/**
 * Класс, реализующий обработку данных для команды register.
 *
 * @author rinat
 */
public class RegisterExecutor extends CommandExecutor {
    private final LoginManager loginManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param loginManager Менеджер аутентификации
     * @param userLevel Уровень доступа
     */
    public RegisterExecutor(LoginManager loginManager, UserLevel userLevel) {
        super(CommandType.REGISTER, userLevel);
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
        final RegisterRequest registerRequest = (RegisterRequest) serverRequest.request();
        String message;
        boolean result;
        try {
            message = loginManager.register(serverRequest.address(), registerRequest.getName(),
                    registerRequest.getPassword());
            result = true;
        } catch (ServerAuthenticationException e) {
            message = e.getMessage();
            result = false;
        }
        return new RegisterResponse(message, result);
    }
}
