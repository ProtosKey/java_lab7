package server;

import config.exception.ConfigException;
import server.application.ServerInitializer;
import server.config.ArgsExtractor;
import shared.loggers.ConsoleLogger;
import shared.loggers.Logger;

/**
 * Класс, отвечающий за запуск приложения.
 *
 * @author rinat
 */
public class Application {
    /**
     * Точка входа в программу.
     *
     * @param args аргументы запуска программы
     */
    public static void main(String[] args) {
        final Logger logger = new ConsoleLogger(true);
        try {
            final ArgsExtractor extractor = new ArgsExtractor();
            final ServerInitializer runner = new ServerInitializer(extractor.extract(args), logger);
            runner.init();
        } catch (ConfigException e) {
            logger.logError(e.getMessage());
        }
    }
}
