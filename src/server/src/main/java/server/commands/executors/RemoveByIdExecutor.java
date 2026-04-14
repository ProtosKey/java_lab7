package server.commands.executors;

import api.commands.requests.RemoveByIdRequest;
import api.commands.responses.RemoveByIdResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.exceptions.ServerManagerException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды remove_by_id.
 *
 * @author rinat
 */
public class RemoveByIdExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public RemoveByIdExecutor(CollectionService collectionManager, UserLevel userLevel,
                              UserLevel superLevel) {
        super(CommandType.REMOVE_BY_ID, userLevel);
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
        final RemoveByIdRequest removeByIdRequest = (RemoveByIdRequest) serverRequest.request();
        String message;
        boolean isRemoved;
        try {
            message = collectionManager.removeById(removeByIdRequest.getId(), serverRequest.name(),
                    serverRequest.userLevel().isEnough(superLevel));
            isRemoved = true;
        } catch (ServerManagerException e) {
            message = e.getMessage();
            isRemoved = false;
        }
        return new RemoveByIdResponse(message, isRemoved);
    }
}
