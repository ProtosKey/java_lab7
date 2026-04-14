package server.commands.executors;

import api.commands.responses.PrintFieldDescendingFormOfEducationResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;
import server.processor.CollectionService;

/**
 * Класс выполнения запросов команды print_field_descending_form_of_education.
 *
 * @author rinat
 */
public class PrintFieldExecutor extends CommandExecutor {
    private final CollectionService collectionManager;
    private final UserLevel superLevel;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param collectionManager Менеджер коллекции
     * @param userLevel Уровень доступа
     * @param superLevel Максимальный доступ
     */
    public PrintFieldExecutor(CollectionService collectionManager, UserLevel userLevel,
                              UserLevel superLevel) {
        super(CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION, userLevel);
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
        return new PrintFieldDescendingFormOfEducationResponse(
                collectionManager.printGetFieldDescendingFormOfEducation(serverRequest.name(),
                        serverRequest.userLevel().isEnough(superLevel)));
    }
}
