package client.commands.handlers;

import api.utils.HistoryUnit;
import client.commands.basic.CommandHandler;
import core.commands.CommandType;

/**
 * Класс, реализующий обработку данных для команды history.
 *
 * @author rinat
 */
public class HistoryHandler extends CommandHandler {
    /**
     * История вызова команд.
     */
    private final HistoryUnit<String> history;

    /**
     * Конструктор класса.
     *
     * @param history История вызова команд
     */
    public HistoryHandler(HistoryUnit<String> history) {
        super(CommandType.HISTORY);
        this.history = history;
    }

    /**
     * Метод обработки данных клиента.
     *
     * @return Вывод работы команды
     */
    @Override
    public String execute() {
        if (history.isEmpty()) {
            return "История вызова команд пуста!";
        }
        final StringBuilder result = new StringBuilder();
        final var ref = new Object() {
            int counter = 1;
            boolean first = true;
        };
        history.getHistory().forEach(command -> {
            if (ref.first) {
                ref.first = false;
            } else {
                result.append('\n');
            }
            result.append(String.format("%d) %s", ref.counter++, command));
        });
        return result.toString();
    }
}
