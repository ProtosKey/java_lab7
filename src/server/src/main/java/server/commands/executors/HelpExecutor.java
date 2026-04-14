package server.commands.executors;

import api.commands.responses.HelpResponse;
import core.commands.CommandType;
import core.protocol.Response;
import database.utils.UserLevel;
import java.util.HashMap;
import server.commands.basic.CommandExecutor;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerCommandException;

/**
 * Класс, реализующий обработку данных для команды help.
 *
 * @author rinat
 */
public class HelpExecutor extends CommandExecutor {
    private final HashMap<CommandType, CommandExecutor> commands;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param commands Список команд
     * @param userLevel Уровень доступа
     */
    public HelpExecutor(HashMap<CommandType, CommandExecutor> commands, UserLevel userLevel) {
        super(CommandType.HELP, userLevel);
        this.commands = commands;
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
        final StringBuilder result = new StringBuilder();
        final var ref = new Object() {
            boolean first = true;
            final UserLevel userLevel = serverRequest.userLevel();
        };
        commands.values().forEach(command -> {
            if (!ref.userLevel.isEnough(command.getUserLevel())) {
                return;
            }
            if (ref.first) {
                ref.first = false;
            } else {
                result.append("\n");
            }
            result.append(String.format("%s: %s", command.getType().getCommandName(),
                    command.getType().getDescription()));
        });
        return new HelpResponse(result.toString());
    }
}
