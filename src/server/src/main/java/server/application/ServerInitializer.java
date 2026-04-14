package server.application;

import config.application.Initializer;
import config.exception.ConfigException;
import core.protocol.Request;
import core.rules.RequestValidator;
import database.exceptions.DataBaseException;
import database.processor.DataBaseFacade;
import java.util.LinkedHashSet;
import java.util.List;
import server.config.ServerConfig;
import server.network.ServerGateway;
import server.processor.CollectionService;
import server.processor.CommandProcessor;
import server.processor.LoginManager;
import server.rules.CollectionValidator;
import shared.domain.StudyGroup;
import shared.exceptions.SharedValidatorException;
import shared.loggers.Logger;
import shared.rules.Validator;

/**
 * Класс для инициализации серверных классов.
 *
 * @author rinat
 */
public class ServerInitializer implements Initializer {
    private static final Validator<CollectionService> COLLECTION_VALIDATOR =
            new CollectionValidator();
    private final ServerConfig serverConfig;
    private final Logger logger;

    /**
     * Конструктор класса.
     *
     * @param serverConfig Конфиг сервера
     * @param logger Класс для вывода сообщений
     */
    public ServerInitializer(ServerConfig serverConfig, Logger logger) {
        this.serverConfig = serverConfig;
        this.logger = logger;
    }

    /**
     * Метод для старта инициализации сервера.
     */
    @Override
    public void init() throws ConfigException {
        CollectionService collectionService;
        final DataBaseFacade dataBaseFacade;
        final LoginManager loginManager;
        try {
            dataBaseFacade = new DataBaseFacade(logger);
            loginManager = new LoginManager(dataBaseFacade);
            try {
                final List<StudyGroup> groups = dataBaseFacade.getDomain();
                collectionService = new CollectionService(dataBaseFacade,
                        new LinkedHashSet<>(groups));
                COLLECTION_VALIDATOR.validate(collectionService);
                logger.logMessage("Коллекция была успешно прочитана");
            } catch (SharedValidatorException e) {
                dataBaseFacade.clear();
                collectionService = new CollectionService(dataBaseFacade);
                logger.logMessage(e.getMessage());
            }
        } catch (DataBaseException e) {
            throw new ConfigException(e.getMessage());
        }
        final CommandProcessor commandProcessor = new CommandProcessor();
        commandProcessor.initializeExecutors(collectionService, loginManager);
        final Validator<Request> requestValidator = new RequestValidator();
        final ServerGateway server = new ServerGateway(serverConfig.port(),
                logger, serverConfig.timeouts(), commandProcessor, loginManager,
                requestValidator);
        final AppManager appManager = new AppManager(server, logger);
        appManager.start();
    }
}
