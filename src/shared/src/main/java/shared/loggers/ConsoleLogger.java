package shared.loggers;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Класс для записи логов в консоль.
 *
 * @author rinat 
 */
public class ConsoleLogger implements Logger {
    private final boolean isAdditionalInformation;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM HH:mm:ss");

    /**
     * Конструктор класса. 
     *
     * @param isAdditionalInformation Нужно ли выводить дополнительную информацию
     */
    public ConsoleLogger(boolean isAdditionalInformation) {
        this.isAdditionalInformation = isAdditionalInformation;
    }

    /**
     * Метод для вывода логов в консоль.
     *
     * @param message Сообщение
     */
    @Override
    public void logMessage(String message) {
        System.out.println((isAdditionalInformation ? String.format("[%s] ",
                dateFormat.format(new Date())) : "") + message);
    }

    /**
     * Метод для вывода лога ошибки в консоль.
     *
     * @param message Сообщение ошибки
     */
    @Override
    public void logError(String message) {
        System.out.println((isAdditionalInformation ? String.format("[%s] [Error] ",
                dateFormat.format(new Date())) : "Ошибка: ") + message);
    }
}
