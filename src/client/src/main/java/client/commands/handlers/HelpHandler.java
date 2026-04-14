package client.commands.handlers;

import api.commands.requests.HelpRequest;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды help.
 *
 * @author rinat
 */
public class HelpHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public HelpHandler(ClientExecutor clientExecutor) {
        super(CommandType.HELP);
        this.clientExecutor = clientExecutor;
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     */
    @Override
    public String execute() throws ClientCommandException {
        try {
            final Request request = new HelpRequest();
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
