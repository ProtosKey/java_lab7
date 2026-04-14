package client;

import client.application.ClientInitializer;
import client.config.ArgsExtractor;
import config.exception.ConfigException;
import shared.loggers.ConsoleLogger;
import shared.loggers.Logger;

/**
 * Main класс.
 *
 * @author rinat
 */
public class Application {
    /**
     * Main метод.
     *
     * @param args Аргументы программы
     */
    public static void main(String[] args) {
        final Logger logger = new ConsoleLogger(false);
        try {
            final ArgsExtractor extractor = new ArgsExtractor();
            final ClientInitializer initializer =
                    new ClientInitializer(extractor.extract(args), logger);
            initializer.init();
        } catch (ConfigException e) {
            logger.logError(e.getMessage());
        }
    }
}
