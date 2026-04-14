package server.application;

import server.exceptions.ServerNetworkException;
import server.network.ServerGateway;
import shared.loggers.Logger;

/**
 * Класс для управления и старта сервера.
 *
 * @author rinat
 */
public class AppManager {
    private final ServerGateway serverGateway;
    private final Logger logger;

    /**
     * Конструктор класса.
     *
     * @param serverGateway Сервер
     * @param logger Класс для вывода сообщений
     */
    public AppManager(ServerGateway serverGateway, Logger logger) {
        this.serverGateway = serverGateway;
        this.logger = logger;
    }

    /**
     * Метод для старта сервера.
     */
    public void start() {
        try {
            serverGateway.run();
        } catch (ServerNetworkException e) {
            logger.logMessage(String.format("сервера завершил работу: %s", e.getMessage()));
        }
    }
}
