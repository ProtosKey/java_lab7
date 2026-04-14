package server.commands.executors;

import api.commands.requests.UpdateRequest;
import api.commands.responses.UpdateResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.exceptions.ServerManagerException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды update.
 *
 * @author rinat
 */
public class UpdateExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public UpdateExecutor(CollectionService collectionManager, UserLevel userLevel,
                          UserLevel superLevel) {
        super(CommandType.UPDATE, userLevel);
        this.superLevel = superLevel;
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
        final UpdateRequest updateRequest = (UpdateRequest) serverRequest.request();
        String message;
        boolean isUpdated;
        try {
            final int id = updateRequest.getId();
            message = collectionManager.update(id, updateRequest.getStudyGroup(),
                    serverRequest.name(), serverRequest.userLevel().isEnough(superLevel));
            isUpdated = true;
        } catch (ServerManagerException e) {
            message = e.getMessage();
            isUpdated = false;
        }
        return new UpdateResponse(message, isUpdated);
    }
}
