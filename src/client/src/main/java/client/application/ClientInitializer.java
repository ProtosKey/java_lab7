package client.application;

import client.commands.basic.ClientExecutor;
import client.config.ClientConfig;
import client.exceptions.ClientNetworkException;
import client.network.ClientGateway;
import client.processor.CommandProcessor;
import client.util.DataReader;
import client.util.DomainBuilder;
import config.application.Initializer;
import config.exception.ConfigException;
import shared.loggers.Logger;

/**
 * Класс для создания и инициализации классов программы.
 *
 * @author rinat
 */
public class ClientInitializer implements Initializer {
    private final ClientConfig config;
    private final Logger logger;

    /**
     * Конструктор класса.
     *
     * @param config Конфиг-класс
     * @param logger Класс для записи сообщений
     */
    public ClientInitializer(ClientConfig config, Logger logger) {
        this.config = config;
        this.logger = logger;
    }

    /**
     * Метод для инициализации приложения.
     *
     * @throws ConfigException Ошибка инициализации
     */
    public void init() throws ConfigException {
        final DataReader data = new DataReader(logger);
        final DomainBuilder domainBuilder = new DomainBuilder(logger, data, config.buildSize());
        final ClientGateway clientGateway;
        try {
            clientGateway = new ClientGateway(config.host(), config.port(), data, logger,
                    config.timeouts(), config.maxSizePacket());
        } catch (ClientNetworkException e) {
            throw new ConfigException(e.getMessage());
        }
        final CommandProcessor processor = new CommandProcessor(config.size(), data);
        processor.initialize(new ClientExecutor(clientGateway), domainBuilder, logger);
        final AppManager appRunner = new AppManager(processor, logger, clientGateway);
        appRunner.start();
    }
}
