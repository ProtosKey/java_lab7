package client.commands.handlers;

import client.commands.basic.CommandHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import client.exceptions.ClientEndException;
import client.processor.CommandProcessor;
import client.processor.Runner;
import client.util.DataReader;
import core.commands.CommandType;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Stack;
import shared.loggers.Logger;

/**
 * Класс, реализующий обработку данных для команды execute_script.
 *
 * @author rinat
 */
public class ExecuteScriptHandler extends CommandHandler {
    private final DataReader dataReader;
    private final Stack<String> paths;
    private final Runner runner;




    /**
     * Конструктор класса.
     *
     * @param processor Менеджер команд
     * @param data Класс для чтения данных со строки
     * @param logger Класс для записи логов
     */
    public ExecuteScriptHandler(CommandProcessor processor, DataReader data, Logger logger) {
        super(CommandType.EXECUTE_SCRIPT);
        this.paths = new Stack<>();
        this.runner = new Runner(processor, logger);
        this.dataReader = data;
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     * @throws ClientCommandException Ошибка сети или команды
     */
    @Override
    public String execute() throws ClientCommandException {
        boolean isAdded = false;
        try {
            if (commandArgs.isEmpty()) {
                throw new ClientCommandException("Не введены аргументы");
            }
            final String path = commandArgs.get(0);
            if (paths.contains(path)) {
                throw new ClientCommandException("Скрипт зациклен");
            }
            paths.add(path);
            isAdded = true;
            dataReader.setInputStream(new FileInputStream(path));
            try {
                runner.run();
            } catch (ClientDataException ignored) {
                return "Скрипт выполнен!";
            }
            throw new ClientCommandException("неожиданная ошибка");
        } catch (ClientEndException e) {
            throw e;
        } catch (IOException | ClientCommandException e) {
            throw new ClientCommandException(e.getMessage(), getType().getCommandName());
        } finally {
            if (isAdded) {
                dataReader.setPreInputStream();
                paths.pop();
            }
        }
    }
}
