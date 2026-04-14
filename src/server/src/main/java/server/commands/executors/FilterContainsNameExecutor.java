package server.commands.executors;

import api.commands.requests.FilterContainsNameRequest;
import api.commands.responses.FilterContainsNameResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды filter_contains_name.
 *
 * @author rinat
 */
public class FilterContainsNameExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public FilterContainsNameExecutor(CollectionService collectionManager, UserLevel userLevel,
                                      UserLevel superLevel) {
        super(CommandType.FILTER_CONTAINS_NAME, userLevel);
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
        final FilterContainsNameRequest filterContainsNameRequest =
                (FilterContainsNameRequest) serverRequest.request();
        return new FilterContainsNameResponse(collectionManager.filterContainsName(
                filterContainsNameRequest.getName(),
                serverRequest.name(),
                serverRequest.userLevel().isEnough(superLevel)));
    }
}
