package client.commands.handlers;

import api.commands.requests.AddRequest;
import api.commands.responses.AddResponse;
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
 * Класс, реализующий обработку данных для команды add.
 *
 * @author rinat
 */
public class AddHandler extends CommandHandler {
    private final DomainBuilder domBuilder;
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param domBuilder Сборщик базовых классов
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public AddHandler(DomainBuilder domBuilder, ClientExecutor clientExecutor) {
        super(CommandType.ADD);
        this.clientExecutor = clientExecutor;
        this.domBuilder = domBuilder;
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
            final Request request = new AddRequest(domBuilder.buildStudyGroup());
            final Response response = clientExecutor.execute(request);
            if (!response.getType().equals(getType())) {
                throw new ClientCommandException("тип ответа не соответствует",
                        getType().getCommandName());
            }
            if (!response.isExecuted() || !((AddResponse) response).isAdded()) {
                throw new ClientCommandException(response.getResponse(),
                        getType().getCommandName());
            }
            return response.getResponse();
        } catch (ClientBuilderException | ClientNetworkException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        }
    }
}
