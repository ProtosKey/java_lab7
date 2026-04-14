package client.commands.handlers;

import api.commands.requests.PrintFieldDescendingFormOfEducationRequest;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientNetworkException;
import core.commands.CommandType;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс, реализующий обработку данных для команды print_field_descending_form_of_education.
 *
 * @author rinat
 */
public class PrintFieldDescendingFormOfEducationHandler extends CommandHandler {
    /**
     * Клиент для связи с сервером.
     */
    private final ClientExecutor clientExecutor;

    /**
     * Конструктор класса.
     *
     * @param clientExecutor Класс для отправки данных на сервер
     */
    public PrintFieldDescendingFormOfEducationHandler(ClientExecutor clientExecutor) {
        super(CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION);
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
            final Request request = new PrintFieldDescendingFormOfEducationRequest();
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
