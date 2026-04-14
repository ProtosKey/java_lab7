package client.commands.handlers;

import api.commands.requests.CheckIdRequest;
import api.commands.responses.CheckIdResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды add.
 *
 * @author rinat
 */
public class CheckIdHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public CheckIdHandler(ClientExecutor clientExecutor) {
        super(CommandType.CHECK_ID);
        this.clientExecutor = clientExecutor;
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     * @throws ClientCommandException Ошибка сети или команды
     * @throws ClientDataException Данные закончились
     */
    @Override
    public String execute() throws ClientCommandException, ClientDataException {
        if (commandArgs.isEmpty()) {
            throw new ClientCommandException("неверный формат аргументов: <id>",
                    getType().getCommandName());
        }
        final String token = commandArgs.get(0);
        try {
            final Request request = new CheckIdRequest(Integer.parseInt(token));
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((CheckIdResponse) response).isSuccess()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        } catch (NumberFormatException e) {
            throw new ClientCommandException(String.format("\"%s\" должно быть числом", token),
                    getType().getCommandName());
        }
    }
}
