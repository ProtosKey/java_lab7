package server.commands.executors;

import api.commands.requests.AddIfMinRequest;
import api.commands.responses.AddIfMinResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.exceptions.ServerManagerException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды add_if_min.
 *
 * @author rinat
 */
public class AddIfMinExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public AddIfMinExecutor(CollectionService collectionManager, UserLevel userLevel,
                            UserLevel superLevel) {
        super(CommandType.ADD_IF_MIN, userLevel);
        this.collectionManager = collectionManager;
        this.superLevel = superLevel;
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
        final AddIfMinRequest addIfMinRequest = (AddIfMinRequest) serverRequest.request();
        String message;
        boolean result;
        try {
            message = collectionManager.addIfMin(addIfMinRequest.getStudyGroup(),
                    serverRequest.name(), serverRequest.userLevel().isEnough(superLevel));
            result = true;
        } catch (ServerManagerException e) {
            message = e.getMessage();
            result = false;
        }
        return new AddIfMinResponse(message, result);
    }
}
