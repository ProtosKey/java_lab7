package client.network;

import api.exceptions.ApiPacketException;
import api.utils.PacketPreparer;
import api.utils.SerializationUnit;
import client.exceptions.ClientNetworkException;
import client.util.DataReader;
import core.protocol.Request;
import core.protocol.Response;
import core.rules.ResponseValidator;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeUnit;
import shared.exceptions.SharedValidatorException;
import shared.loggers.Logger;
import shared.rules.Validator;

/**
 * Класс, отвечающий за работу взаимодействие пользователя и сервера.
 *
 * @author rinat
 */
public class ClientGateway {
    private static final Validator<Response> RESPONSE_VALIDATOR = new ResponseValidator();
    private static final int RECONNECT_ATTEMPTS = 3;
    private static final long RECONNECT_DELAY_MS = 2000;
    private final int maxSize;
    private final int timeouts;
    private final DataReader data;
    private final Logger logger;
    private final String host;
    private final int port;
    private Socket client;
    private volatile boolean connected = false;

    /**
     * Конструктор для создания новых объектов класса.
     *
     * @param host Адрес сервера
     * @param port Порт сервера
     * @param data Класс для чтения
     * @param logger Класс для вывода логов
     * @throws ClientNetworkException Ошибка сети
     */
    public ClientGateway(String host, int port, DataReader data,
                         Logger logger, int timeouts, int maxSize)
            throws ClientNetworkException {
        this.host = host;
        this.port = port;
        this.data = data;
        this.logger = logger;
        this.timeouts = timeouts;
        this.maxSize = maxSize;

        connect();
    }

    /**
     * Метод для установки соединения с сервером.
     */
    private void connect() throws ClientNetworkException {
        int attempts = 0;
        while (attempts < RECONNECT_ATTEMPTS) {
            try {
                this.client = new Socket();
                this.client.setSoTimeout(timeouts);
                this.client.connect(new InetSocketAddress(host, port), timeouts);

                this.connected = true;
                this.logger.logMessage("Успешно подключен к серверу");
                return;
            } catch (UnknownHostException e) {
                throw new ClientNetworkException("недействительный адрес сервера: " + host);
            } catch (SocketTimeoutException e) {
                attempts++;
                logger.logError("таймаут подключения к серверу. Попытка " + attempts
                        + " из " + RECONNECT_ATTEMPTS);
            } catch (IOException e) {
                attempts++;
                logger.logError("ошибка подключения к серверу. Попытка " + attempts
                        + " из " + RECONNECT_ATTEMPTS + ": " + e.getMessage());
            }
            if (attempts < RECONNECT_ATTEMPTS) {
                try {
                    TimeUnit.MILLISECONDS.sleep(RECONNECT_DELAY_MS);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new ClientNetworkException("подключение прервано");
                }
            }
        }
        throw new ClientNetworkException("не удалось подключиться к серверу после "
                + RECONNECT_ATTEMPTS + " попыток");
    }

    /**
     * Метод для отправки запроса на сервер.
     *
     * @param request Запрос от пользователя
     * @return Ответ сервера
     * @throws ClientNetworkException Ошибка сети или чтения/записи
     */
    public Response sendRequest(Request request) throws ClientNetworkException {
        if (!connected) {
            reconnect();
        }

        boolean success = false;
        int attempts = 0;
        while (attempts < RECONNECT_ATTEMPTS) {
            try {
                final byte[] data = PacketPreparer.addHeader(SerializationUnit
                        .encodeRequest(request));
                final ServerDataHandler dataHandler = new ServerDataHandler(maxSize, timeouts);
                if (client.isClosed() || !client.isConnected()) {
                    throw new ClientNetworkException("соединение разорвано");
                }
                dataHandler.writeData(client.getOutputStream(), data);
                success = true;
                return handleResponse(dataHandler);
            } catch (SocketTimeoutException e) {
                attempts++;
                logger.logError("ошибка сети при отправке запроса. Попытка " + attempts
                        + " из " + RECONNECT_ATTEMPTS + ": " + e.getMessage());
                if (attempts < RECONNECT_ATTEMPTS) {
                    reconnect();
                }
            } catch (IOException e) {
                throw new ClientNetworkException("неожиданная ошибка при отправке запроса");
            } catch (ApiPacketException e) {
                throw new ClientNetworkException("ошибка формата запроса: " + e.getMessage());
            } finally {
                if (!success) {
                    connected = false;
                }
            }
        }
        throw new ClientNetworkException("не удалось отправить запрос после "
                + RECONNECT_ATTEMPTS + " попыток");
    }

    private Response handleResponse(ServerDataHandler dataHandler) throws ClientNetworkException {
        boolean success = false;
        try {
            if (client.isClosed() || !client.isConnected()) {
                reconnect();
                throw new ClientNetworkException("соединение разорвано во время ожидания ответа");
            }
            final Response response = readResponse(dataHandler
                    .readServerData(client.getInputStream()));
            success = true;
            return response;
        } catch (SocketTimeoutException e) {
            throw new ClientNetworkException("ошибка сети при получении ответа: "
                    + e.getMessage());
        } catch (IOException e) {
            throw new ClientNetworkException("Неожиданная ошибка при чтении ответа: "
                    + e.getMessage());
        } finally {
            if (!success) {
                connected = false;
            }
        }
    }

    private Response readResponse(byte[] data) throws ClientNetworkException {
        try {
            final Response response = SerializationUnit.decodeResponse(data);
            RESPONSE_VALIDATOR.validate(response);
            return response;
        } catch (ApiPacketException | SharedValidatorException e) {
            throw new ClientNetworkException("некорректный ответ от сервера: " + e.getMessage());
        }
    }

    /**
     * Метод для повторного подключения к серверу.
     */
    private void reconnect() throws ClientNetworkException {
        closeConnection();
        connect();
    }

    /**
     * Закрывает текущее соединение.
     */
    private void closeConnection() {
        if (client != null && !client.isClosed()) {
            try {
                client.close();
            } catch (IOException e) {
                logger.logError("неожиданная ошибка при закрытии соединения");
            }
        }
        connected = false;
    }

    /**
     * Метод для закрытия класса.
     */
    public void close() {
        closeConnection();
        data.close();
        logger.logMessage("Соединение с сервером закрыто");
    }
}
