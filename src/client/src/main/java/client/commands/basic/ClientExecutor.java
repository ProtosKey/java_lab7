package client.commands.basic;

import client.exceptions.ClientNetworkException;
import client.network.ClientGateway;
import core.protocol.Request;
import core.protocol.Response;

/**
 * Класс для отправки запросов на сервер.
 *
 * @author rinat
 */
public class ClientExecutor {
    private final ClientGateway client;

    /**
     * Конструктор класса.
     *
     * @param client Клиент для отправки запроса
     */
    public ClientExecutor(ClientGateway client) {
        this.client = client;
    }

    /**
     * Метод для отправки данных на сервер.
     *
     * @param request Запрос для сервера
     * @return Ответ сервера
     * @throws ClientNetworkException Ошибка сети
     */
    public Response execute(Request request) throws ClientNetworkException {
        final Response response = client.sendRequest(request);
        if (response.getType() == null) {
            throw new ClientNetworkException(response.getResponse());
        }
        return response;
    }
}
