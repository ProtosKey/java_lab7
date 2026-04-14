package core.commands;

import core.exceptions.CoreCommandException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * Класс с названиями всех команд.
 *
 * @author rinat
 */
public enum CommandType implements Serializable {
    USERS("users", "Вывести список всех пользователей"),
    LOGIN("login", "Войти в аккаунт"),
    LOGOUT("logout", "Выйти из аккаунта"),
    REGISTER("register", "Зарегистрировать в системе"),
    DELETE("delete", "Удалить пользователя"),
    CHANGE("change", "Изменить данные пользователя"),
    CHECK_ID("check_id", "Проверить, если ли данный id"),
    ADD("add", "Добавить новый элемент в коллекцию"),
    ADD_IF_MIN("add_if_min", "Добавить новый элемент в коллекцию,"
            + " если его значение меньше, чем у наименьшего элемента этой коллекции"),
    CLEAR("clear", "Очистить коллекцию"),
    EXECUTE_SCRIPT("execute_script", "Считать и исполнить скрипт из указанного файла. "
            + "В скрипте содержатся команды в таком же виде, "
            + "в котором их вводит пользователь в интерактивном режиме."),
    EXIT("exit", "Завершить программу (без сохранения в файл)"),
    FILTER_CONTAINS_NAME("filter_contains_name", "Вывести элементы,"
            + " значение поля name которых содержит заданную подстроку"),
    HELP("help", "Вывести справку по доступным командам"),
    HISTORY("history", "Вывести последние команды"),
    INFO("info", "Вывести в стандартный поток вывода информацию о коллекции"
            + " (количество элементов и так далее)"),
    PRINT_FIELD_DESCENDING_FORM_OF_EDUCATION("print_field_descending_form_of_education",
            "Вывести значения поля "
            + "formOfEducation всех элементов в порядке убывания"),
    PRINT_UNIQUE_SHOULD_BE_EXPELLED("print_unique_should_be_expelled",
            "Вывести уникальные значения поля shouldBeExpelled всех элементов в коллекции"),
    REMOVE_BY_ID("remove_by_id", "Удалить элемент из коллекции по его id"),
    REMOVE_LOWER("remove_lower", "Удалить из коллекции все элементы, меньшие, чем заданный"),
    SAVE("save", "Сохранить коллекцию в файл"),
    SHOW("show", "Вывести в стандартный поток вывода все элементы "
            + "коллекции в строковом представлении"),
    UPDATE("update", "Обновить значение элемента коллекции, id которого равен заданному");
    private final String name;
    private final String description;

    CommandType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Геттер для поля.
     *
     * @return Имя команды
     */
    public String getCommandName() {
        return name;
    }

    /**
     * Геттер для поля.
     *
     * @return Описание команды
     */
    public String getDescription() {
        return description;
    }

    /**
     * Метод для чтения команды по строке.
     *
     * @param token Имя команды
     * @return Подходящий enum
     * @throws CoreCommandException Такое имя команды не существует
     */
    public static CommandType fromString(String token) throws CoreCommandException {
        try {
            return CommandType.valueOf(token.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new CoreCommandException("команда не найдена", token);
        }
    }

    /**
     * Метод для поиска предположений о команде.
     *
     * @param partialInput Неполное имя команды
     * @return Список предполагаемых имен команд
     */
    public static List<String> findSuggestions(String partialInput) {
        final String normalized = partialInput.trim().toLowerCase();
        return Arrays.stream(values())
                .map(CommandType::getCommandName)
                .filter(name -> name.startsWith(normalized))
                .toList();
    }
}
