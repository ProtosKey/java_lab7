package client.processor;

import api.utils.HistoryUnit;
import client.commands.basic.ClientExecutor;
import client.commands.basic.CommandHandler;
import client.commands.handlers.AddHandler;
import client.commands.handlers.AddIfMinHandler;
import client.commands.handlers.ChangeHandler;
import client.commands.handlers.CheckIdHandler;
import client.commands.handlers.ClearHandler;
import client.commands.handlers.DeleteHandler;
import client.commands.handlers.ExecuteScriptHandler;
import client.commands.handlers.ExitHandler;
import client.commands.handlers.FilterContainsNameHandler;
import client.commands.handlers.HelpHandler;
import client.commands.handlers.HistoryHandler;
import client.commands.handlers.InfoHandler;
import client.commands.handlers.LoginHandler;
import client.commands.handlers.LogoutHandler;
import client.commands.handlers.PrintFieldDescendingFormOfEducationHandler;
import client.commands.handlers.PrintUniqueShouldBeExpelledHandler;
import client.commands.handlers.RegisterHandler;
import client.commands.handlers.RemoveByIdHandler;
import client.commands.handlers.RemoveLowerHandler;
import client.commands.handlers.SaveHandler;
import client.commands.handlers.ShowHandler;
import client.commands.handlers.UpdateHandler;
import client.commands.handlers.UsersHandler;
import client.exceptions.ClientCommandException;
import client.exceptions.ClientDataException;
import client.util.DataReader;
import client.util.DomainBuilder;
import core.commands.CommandType;
import core.exceptions.CoreCommandException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import shared.loggers.Logger;

/**
 * Класс для обработки и чтения запроса клиента.
 *
 * @author rinat
 */
public class CommandProcessor {
    private final HashMap<CommandType, CommandHandler> commands;
    private final HistoryUnit<String> history;
    private final DataReader data;

    /**
     * Конструктор для создания нового объекта класса.
     *
     * @param size Размер истории
     * @param data Класс для чтения
     */
    public CommandProcessor(int size, DataReader data) {
        this.data = data;
        this.commands = new HashMap<>();
        this.history = new HistoryUnit<>(size);
    }

    /**
     * Метод инициализации.
     *
     * @param clientExecutor Класс для отправки запросов
     * @param domainBuilder Строитель классов
     * @param logger Класс для записи логов
     */
    public void initialize(ClientExecutor clientExecutor,
                           DomainBuilder domainBuilder, Logger logger) {
        this.commands.put(CommandType.CHANGE,
                new ChangeHandler(clientExecutor));
        this.commands.put(CommandType.DELETE,
                new DeleteHandler(clientExecutor));
        this.commands.put(CommandType.LOGIN,
                new LoginHandler(clientExecutor));
        this.commands.put(CommandType.LOGOUT,
                new LogoutHandler(clientExecutor));
        this.commands.put(CommandType.REGISTER,
                new RegisterHandler(clientExecutor));
        this.commands.put(CommandType.USERS,
                new UsersHandler(clientExecutor));
        this.commands.put(CommandType.CHECK_ID,
                new CheckIdHandler(clientExecutor));
        this.commands.put(CommandType.ADD,
                new AddHandler(domainBuilder, clientExecutor));
        this.commands.put(CommandType.ADD_IF_MIN,
                new AddIfMinHandler(domainBuilder, clientExecutor));
        this.commands.put(CommandType.CLEAR,
                new ClearHandler(clientExecutor));
        this.commands.put(CommandType.EXECUTE_SCRIPT,
                new ExecuteScriptHandler(this, data, logger));
        this.commands.put(CommandType.EXIT,
                new ExitHandler());
        this.commands.put(CommandType.FILTER_CONTAINS_NAME,
                new FilterContainsNameHandler(clientExecutor));
        this.commands.put(CommandType.HELP,
                new HelpHandler(clientExecutor));
        this.commands.put(CommandType.HISTORY,
                new HistoryHandler(history));
        this.commands.put(CommandType.INFO,
                new InfoHandler(clientExecutor));
        this.commands.put(CommandType.PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION,
                new PrintFieldDescendingFormOfEducationHandler(clientExecutor));
        this.commands.put(CommandType.PRINT_UNIQUE_SHOULD_BE_EXPELLED,
                new PrintUniqueShouldBeExpelledHandler(clientExecutor));
        this.commands.put(CommandType.REMOVE_BY_ID,
                new RemoveByIdHandler(clientExecutor));
        this.commands.put(CommandType.REMOVE_LOWER,
                new RemoveLowerHandler(clientExecutor));
        this.commands.put(CommandType.SAVE,
                new SaveHandler(clientExecutor));
        this.commands.put(CommandType.SHOW,
                new ShowHandler(clientExecutor));
        this.commands.put(CommandType.UPDATE,
                new UpdateHandler(domainBuilder, clientExecutor));
    }

    /**
     * Метод для поиска команды.
     *
     * @return Результат работы команды
     * @throws ClientCommandException Ошибка выполнения команды
     * @throws ClientDataException Данные закончились
     */
    public String readCommand() throws ClientCommandException, ClientDataException {
        final List<String> tokens = Arrays.stream(this.data.readLine().split(" ")).toList();
        if (tokens.isEmpty()) {
            throw new ClientCommandException("введена пустая строка");
        }
        if (tokens.get(0).isEmpty()) {
            return "Комманда не была введена";
        }
        final CommandHandler command;
        try {
            command = commands.get(CommandType.fromString(tokens.get(0)));
        } catch (CoreCommandException e) {
            final StringBuilder builder = new StringBuilder(e.getMessage());
            final List<String> toAdd = CommandType.findSuggestions(tokens.get(0));
            if (!toAdd.isEmpty()) {
                builder.append("\nВозможно вы имели в виду: ");
                final var ref = new Object() {
                    boolean first = true;
                };
                toAdd.forEach(name -> {
                    if (ref.first) {
                        ref.first = false;
                    } else {
                        builder.append(", ");
                    }
                    builder.append(String.format(name));
                });
            }
            return builder.append("\nДля вывода команд выполните help").toString();
        }
        if (command != null) {
            final String result = command
                    .setCommandArgs(tokens.subList(1, tokens.size())).execute();
            history.add(tokens.get(0));
            return result;
        } else {
            throw new ClientCommandException("неожиданная ошибка");
        }
    }
}
