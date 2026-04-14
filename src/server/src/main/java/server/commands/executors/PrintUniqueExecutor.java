package server.commands.executors;

import api.commands.responses.PrintUniqueShouldBeExpelledResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды print_unique_should_be_expelled.
 *
 * @author rinat
 */
public class PrintUniqueExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public PrintUniqueExecutor(CollectionService collectionManager, UserLevel userLevel,
                               UserLevel superLevel) {
        super(CommandType.PRINT_UNIQUE_SHOULD_BE_EXPELLED, userLevel);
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
        return new PrintUniqueShouldBeExpelledResponse(
                collectionManager.printUniqueShouldBeExpelled(serverRequest.name(),
                        serverRequest.userLevel().isEnough(superLevel)));
    }
}
