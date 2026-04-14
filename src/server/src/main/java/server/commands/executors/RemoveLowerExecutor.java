package server.commands.executors;

import api.commands.responses.RemoveLowerResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.exceptions.ServerManagerException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды remove_lower.
 *
 * @author rinat
 */
public class RemoveLowerExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public RemoveLowerExecutor(CollectionService collectionManager, UserLevel userLevel,
                               UserLevel superLevel) {
        super(CommandType.REMOVE_LOWER, userLevel);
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
        System.out.println("askdjfksajdfkas;kfa;sdfj;ksla");
        String message;
        boolean isRemoved;
        try {
            message = collectionManager.removeLower(serverRequest.name(),
                    serverRequest.userLevel().isEnough(superLevel));
            isRemoved = true;
        } catch (ServerManagerException e) {
            message = e.getMessage();
            isRemoved = false;
        }
        return new RemoveLowerResponse(message, isRemoved);
    }
}
