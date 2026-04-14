package client.commands.handlers;

import api.commands.requests.AddIfMinRequest;
import api.commands.responses.AddIfMinResponse;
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
 * Класс, реализующий обработку данных для команды add_if_min.
 *
 * @author rinat
 */
public class AddIfMinHandler extends CommandHandler {
    private final DomainBuilder domBuilder;
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param domBuilder Сборщик базовых классов
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public AddIfMinHandler(DomainBuilder domBuilder, ClientExecutor clientExecutor) {
        super(CommandType.ADD_IF_MIN);
        this.domBuilder = domBuilder;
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
        try {
            final Request request = new AddIfMinRequest(domBuilder.buildStudyGroup());
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((AddIfMinResponse) response).isAdded()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientBuilderException | ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
