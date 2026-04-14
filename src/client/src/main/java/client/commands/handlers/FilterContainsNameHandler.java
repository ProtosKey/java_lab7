package client.commands.handlers;

import api.commands.requests.FilterContainsNameRequest;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды filter_contains_name.
 *
 * @author rinat
 */
public class FilterContainsNameHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public FilterContainsNameHandler(ClientExecutor clientExecutor) {
        super(CommandType.FILTER_CONTAINS_NAME);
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
        if (commandArgs.isEmpty()) {
            throw new ClientCommandException("не был введен аргумент", getType().getCommandName());
        }
        try {
            final Request request = new FilterContainsNameRequest(commandArgs.get(0));
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
