package client.processor;

import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import client.exceptions.ClientEndException;
import shared.loggers.Logger;

/**
 * Класс для запуска обработки запросов клиента.
 *
 * @author rinat
 */
public class Runner {
    private final CommandProcessor processor;
    private final Logger logger;

    /**
     * Конструктор для создания нового объекта класса.
     *
     * @param processor Менеджер команд
     * @param logger Класс для вывода сообщений
     */
    public Runner(CommandProcessor processor, Logger logger) {
        this.processor = processor;
        this.logger = logger;
    }

    /**
     * Метод для старта чтения запросов от пользователя.
     *
     * @throws ClientDataException Данные закончились
     */
    public void run() throws ClientDataException {
        while (true) {
            try {
                this.logger.logMessage(this.processor.readCommand());
            } catch (ClientEndException e) {
                end();
                break;
            } catch (ClientCommandException e) {
                this.logger.logError(e.getMessage());
            }
        }
    }

    /**
     * Метод для вывода прощального сообщения.
     */
    public void end() {
        logger.logMessage("Завершение работы!");
    }
}
