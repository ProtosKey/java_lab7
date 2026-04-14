package client.commands.handlers;

import api.commands.requests.RemoveByIdRequest;
import api.commands.responses.RemoveByIdResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды remove_by_id.
 *
 * @author rinat
 */
public class RemoveByIdHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public RemoveByIdHandler(ClientExecutor clientExecutor) {
        super(CommandType.REMOVE_BY_ID);
        this.clientExecutor = clientExecutor;
    }

    /**
     * Метод исполнения команды.
     *
     * @return Вывод команды
     * @throws ClientCommandException Ошибка исполнения команды
     */
    @Override
    public String execute() throws ClientCommandException {
        if (commandArgs.isEmpty()) {
            throw new ClientCommandException("не был введен аргумент", getType().getCommandName());
        }
        final String param = commandArgs.get(0);
        try {
            final Request request = new RemoveByIdRequest(Integer.parseInt(param));
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((RemoveByIdResponse) response).isRemoved()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (NumberFormatException e) {
            throw new ClientCommandException("введен недопустимый аргумент:"
                    + String.format(" значение \"%s\" должно быть числом", param),
                    getType().getCommandName());
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
