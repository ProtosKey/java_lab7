package shared.loggers;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Класс для записи логов в файл.
 *
 * @author rinat
 */
public class FileLogger implements Logger {
    private final boolean isAdditionalInformation;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM HH:mm:ss");
    private final String filePath;
    private final boolean append;

    /**
     * Конструктор класса.
     *
     * @param isAdditionalInformation Нужна ли дополнительная информация
     * @param filePath Путь для записи логов
     */
    public FileLogger(boolean isAdditionalInformation, String filePath) {
        this(isAdditionalInformation, filePath, true);
    }

    /**
     * Конструктор класса.
     *
     * @param isAdditionalInformation Нужна ли дополнительная информация
     * @param filePath Путь для записи логов
     * @param append Добавлять ли к существующему содержанию файла
     */
    public FileLogger(boolean isAdditionalInformation, String filePath, boolean append) {
        this.isAdditionalInformation = isAdditionalInformation;
        this.filePath = filePath;
        this.append = append;
    }

    /**
     * Метод для записи сообщения в файл.
     *
     * @param message Сообщения для записи
     */
    @Override
    public void logMessage(String message) {
        final String formattedMessage = (isAdditionalInformation ? String.format("[%s]",
                dateFormat.format(new Date())) : "") + message;
        writeToFile(formattedMessage);
    }

    /**
     * Метод для записи ошибки в файл.
     *
     * @param message Сообщение ошибки для записи
     */
    @Override
    public void logError(String message) {
        final String formattedMessage = (isAdditionalInformation ? String.format("[%s] [Error]",
                dateFormat.format(new Date())) : "Ошибка: ") + message;
        writeToFile(formattedMessage);
    }

    private void writeToFile(String message) {
        try (FileWriter writer = new FileWriter(filePath, append)) {
            writer.write(message + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("файл недоступен");
        }
    }
}
