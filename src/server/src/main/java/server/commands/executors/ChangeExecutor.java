package server.commands.executors;

import api.commands.requests.ChangeRequest;
import api.commands.responses.ChangeResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.exceptions.DataBaseDataException;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerCommandException;
import server.processor.LoginManager;

/**
 * Класс выполнения запросов команды change.
 *
 * @author rinat
 */
public class ChangeExecutor extends CommandExecutor {
    private final LoginManager loginManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param loginManager Менеджер аутентификации
     * @param userLevel Уровень доступа
     */
    public ChangeExecutor(LoginManager loginManager, UserLevel userLevel) {
        super(CommandType.CHANGE, userLevel);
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
        final ChangeRequest changeRequest = (ChangeRequest) serverRequest.request();
        String message;
        boolean result;
        try {
            message = loginManager.change(serverRequest.address(), changeRequest.getName(),
                    UserLevel.fromId(changeRequest.getNewValue()));
            result = true;
        } catch (ServerAuthenticationException | DataBaseDataException e) {
            message = e.getMessage();
            result = false;
        }
        return new ChangeResponse(message, result);
    }
}
