package client.commands.handlers;

import api.commands.requests.LoginRequest;
import api.commands.responses.LoginResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды login.
 *
 * @author rinat
 */
public class LoginHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public LoginHandler(ClientExecutor clientExecutor) {
        super(CommandType.LOGIN);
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
                    + " <username> <password>");
        }
        try {
            final Request request = new LoginRequest(commandArgs.get(0), commandArgs.get(1));
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((LoginResponse) response).isLogged()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
