package client.application;

import client.exceptions.ClientDataException;
import client.network.ClientGateway;
import client.processor.CommandProcessor;
import client.processor.Runner;
import shared.loggers.Logger;

/**
 * Класс для запуска приложения.
 *
 * @author rinat
 */
public class AppManager {
    private final CommandProcessor processor;
    private final Logger logger;
    private final ClientGateway clientGateway;

    /**
     * Конструктор класса.
     *
     * @param processor Командный менеджер
     * @param logger Класс для записи логов
     * @param clientGateway Клиент
     */
    public AppManager(CommandProcessor processor, Logger logger, ClientGateway clientGateway) {
        this.processor = processor;
        this.logger = logger;
        this.clientGateway = clientGateway;
    }

    /**
     * Метод для старта приложения.
     */
    public void start() {
        final Runner runner = new Runner(processor, logger);
        logger.logMessage("Для вывода команд введите help");
        try {
            runner.run();
        } catch (ClientDataException e) {
            logger.logError(e.getMessage());
        } finally {
            clientGateway.close();
        }
    }
}
