package server.commands.executors;

import api.commands.requests.CheckIdRequest;
import api.commands.responses.CheckIdResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды check_id.
 *
 * @author rinat
 */
public class CheckIdExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public CheckIdExecutor(CollectionService collectionManager, UserLevel userLevel,
                           UserLevel superLevel) {
        super(CommandType.CHECK_ID, userLevel);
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
        final CheckIdRequest checkIdRequest = (CheckIdRequest) serverRequest.request();
        final int id = checkIdRequest.getId();
        final boolean result = collectionManager.checkId(id, serverRequest.name(),
                serverRequest.userLevel().isEnough(superLevel));
        final String message = result
                ? "Данный id найден"
                : String.format("id <%d> отсутствует", id);
        return new CheckIdResponse(message, result);
    }
}
