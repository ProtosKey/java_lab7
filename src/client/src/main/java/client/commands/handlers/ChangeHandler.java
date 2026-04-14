package client.commands.handlers;

import api.commands.requests.ChangeRequest;
import api.commands.responses.ChangeResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды change.
 *
 * @author rinat
 */
public class ChangeHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public ChangeHandler(ClientExecutor clientExecutor) {
        super(CommandType.CHANGE);
        this.clientExecutor = clientExecutor;
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     * @throws ClientCommandException Ошибка сети или команды
     */
    @Override
    public String execute() throws ClientCommandException {
        if (commandArgs.size() < 2) {
            throw new ClientCommandException("неверный формат аргументов:"
                    + " <username> <user_level>");
        }
        try {
            final int newLevel = Integer.parseInt(commandArgs.get(1));
            final Request request = new ChangeRequest(commandArgs.get(0), newLevel);
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((ChangeResponse) response).isChanged()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        } catch (NumberFormatException e) {
            throw new ClientCommandException(String.format("\"%s\" должно быть числом",
                    commandArgs.get(1)));
        }
    }
}
