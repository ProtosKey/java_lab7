package client.commands.handlers;

import api.commands.requests.RemoveLowerRequest;
import api.commands.responses.RemoveLowerResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды remove_lower.
 *
 * @author rinat
 */
public class RemoveLowerHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public RemoveLowerHandler(ClientExecutor clientExecutor) {
        super(CommandType.REMOVE_LOWER);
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
        try {
            final Request request = new RemoveLowerRequest();
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((RemoveLowerResponse) response).isRemoved()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
