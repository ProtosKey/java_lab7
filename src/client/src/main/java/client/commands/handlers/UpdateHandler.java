package client.commands.handlers;

import api.commands.requests.CheckIdRequest;
import api.commands.requests.UpdateRequest;
import api.commands.responses.CheckIdResponse;
import api.commands.responses.UpdateResponse;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientBuilderException;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import client.exceptions.ClientNetworkException;
import client.util.DomainBuilder;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды update.
 *
 * @author rinat
 */
public class UpdateHandler extends CommandHandler {
    private final ClientExecutor clientExecutor;
    private final DomainBuilder domBuilder;

    /**
     * Конструктор класса.
     *
     * @param domBuilder Сборщик базовых классов
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public UpdateHandler(DomainBuilder domBuilder, ClientExecutor clientExecutor) {
        super(CommandType.UPDATE);
        this.clientExecutor = clientExecutor;
        this.domBuilder = domBuilder;
    }

    /**
     * Метод исполнения команды.
     *
     * @return Вывод команды
     * @throws ClientCommandException Ошибка исполнения команды
     */
    @Override
    public String execute() throws ClientCommandException, ClientDataException {
        if (commandArgs.isEmpty()) {
            throw new ClientCommandException("не был введен аргумент",
                    getType().getCommandName());
        }
        final String param = commandArgs.get(0);
        try {
            final int id = Integer.parseInt(param);
            final Request checkRequest = new CheckIdRequest(id);
            final Response checkResponse = clientExecutor.execute(checkRequest);

            if (!checkResponse.getType().equals(CommandType.CHECK_ID)) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!checkResponse.isExecuted() || !((CheckIdResponse) checkResponse).isSuccess()) {
                throw new ClientCommandException(checkResponse.getResponse(),
                        getType().getCommandName());
            }
            final Request request = new UpdateRequest(id, domBuilder.buildStudyGroup());
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((UpdateResponse) response).isUpdated()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (NumberFormatException e) {
            throw new ClientCommandException("введен недопустимый аргумент: "
                    + String.format(" значение \"%s\" не может быть числом", param),
                    getType().getCommandName());
        } catch (ClientNetworkException | ClientBuilderException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
