package server.processor;

import api.commands.responses.ErrorResponse;
import api.commands.responses.NoSuchCommandResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import java.util.HashMap;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.commands.executors.AddExecutor;
import server.commands.executors.AddIfMinExecutor;
import server.commands.executors.ChangeExecutor;
import server.commands.executors.CheckIdExecutor;
import server.commands.executors.ClearExecutor;
import server.commands.executors.DeleteExecutor;
import server.commands.executors.FilterContainsNameExecutor;
import server.commands.executors.HelpExecutor;
import server.commands.executors.InfoExecutor;
import server.commands.executors.LoginExecutor;
import server.commands.executors.LogoutExecutor;
import server.commands.executors.PrintFieldExecutor;
import server.commands.executors.PrintUniqueExecutor;
import server.commands.executors.RegisterExecutor;
import server.commands.executors.RemoveByIdExecutor;
import server.commands.executors.RemoveLowerExecutor;
import server.commands.executors.ShowExecutor;
import server.commands.executors.UpdateExecutor;
import server.commands.executors.UsersExecutor;
import server.exceptions.ServerCommandException;

/**
 * Класс обработки запросов клиента.
 *
 * @author rinat
 */
public class CommandProcessor {
    private final HashMap<CommandType, CommandExecutor> commands;

    /**
     * Стандартный конструктор.
     */
    public CommandProcessor() {
        this.commands = new HashMap<>();
    }

    /**
     * Класс для инициализации исполнителей команд.
     *
     * @param collection Класс-управление коллекцией
     */
    public void initializeExecutors(CollectionService collection,
                                    LoginManager loginManager) {
        commands.put(CommandType.CHANGE,
                new ChangeExecutor(loginManager, UserLevel.ADMIN));
        commands.put(CommandType.DELETE,
                new DeleteExecutor(loginManager, UserLevel.ADMIN));
        commands.put(CommandType.HELP,
                new HelpExecutor(commands, UserLevel.NEW));
        commands.put(CommandType.LOGIN,
                new LoginExecutor(loginManager, UserLevel.NEW));
        commands.put(CommandType.LOGOUT,
                new LogoutExecutor(loginManager, UserLevel.CHECK));
        commands.put(CommandType.REGISTER,
                new RegisterExecutor(loginManager, UserLevel.NEW));
        commands.put(CommandType.USERS,
                new UsersExecutor(loginManager, UserLevel.ADMIN));
        commands.put(CommandType.CHECK_ID,
                new CheckIdExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.INFO,
                new InfoExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.SHOW,
                new ShowExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.ADD,
                new AddExecutor(collection, UserLevel.STANDARD));
        commands.put(CommandType.UPDATE,
                new UpdateExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.REMOVE_BY_ID,
                new RemoveByIdExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.CLEAR,
                new ClearExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.ADD_IF_MIN,
                new AddIfMinExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.REMOVE_LOWER,
                new RemoveLowerExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.FILTER_CONTAINS_NAME,
                new FilterContainsNameExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.PRINT_UNIQUE_SHOULD_BE_EXPELLED,
                new PrintUniqueExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
        commands.put(CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION,
                new PrintFieldExecutor(collection, UserLevel.STANDARD, UserLevel.ADMIN));
    }

    /**
     * Метод выполнения запросов.
     *
     * @param request Входной запрос для выполнения
     * @return Результат выполнения команды
     */
    public Response executeCommand(ServerRequest request) {
        final CommandType commandType = request.request().getType();
        final CommandExecutor command = commands.get(commandType);
        if (command == null) {
            return new NoSuchCommandResponse(commandType);
        }
        try {
            return command.execute(request);
        } catch (ServerCommandException e) {
            return new ErrorResponse(e.getMessage(), commandType);
        }
    }
}
