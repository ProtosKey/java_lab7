package server.commands.executors;

import api.commands.requests.AddRequest;
import api.commands.responses.AddResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.exceptions.ServerManagerException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды add.
 *
 * @author rinat
 */
public class AddExecutor extends CommandExecutor {
    private final CollectionService collectionManager;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     */
    public AddExecutor(CollectionService collectionManager, UserLevel userLevel) {
        super(CommandType.ADD, userLevel);
        this.collectionManager = collectionManager;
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
        final AddRequest addRequest = (AddRequest) serverRequest.request();
        String message;
        boolean result;
        try {
            message = collectionManager.add(addRequest.getStudyGroup(), serverRequest.name());
            result = true;
        } catch (ServerManagerException e) {
            message = e.getMessage();
            result = false;
        }
        return new AddResponse(message, result);
    }
}
