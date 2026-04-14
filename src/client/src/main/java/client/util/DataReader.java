package client.util;

import client.exceptions.ClientDataException;
import client.exceptions.ClientNoDataException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;
import shared.loggers.Logger;

/**
 * Класс для чтения данных с потоков ввода.
 *
 * @author rinat
 */
public class DataReader {
    private final LinkedList<InputStream> inputStreams;
    private final Logger logger;
    private BufferedReader currentReader;

    /**
     * Конструктор для создания новых объектов класса.
     *
     * @param logger Класс для вывода данных в консоль
     */
    public DataReader(Logger logger) {
        this.logger = logger;
        this.inputStreams = new LinkedList<>();
        this.inputStreams.addLast(System.in);
        this.currentReader = new BufferedReader(new InputStreamReader(System.in));
    }

    /**
     * Метод для перехода к предыдущему потоку ввода.
     */
    public void setPreInputStream() {
        if (this.inputStreams.size() > 1) {
            this.closeLast();
            this.inputStreams.removeLast();
            this.currentReader = new BufferedReader(
                    new InputStreamReader(this.inputStreams.getLast()));
        }
    }

    /**
     * Метод для задания потока ввода.
     *
     * @param inputStreams Поток ввода
     */
    public void setInputStream(InputStream inputStreams) {
        this.closeLast();
        this.inputStreams.add(inputStreams);
        this.currentReader = new BufferedReader(new InputStreamReader(inputStreams));
    }

    /**
     * Метод для чтения строки ввода.
     *
     * @return Строку
     * @throws ClientDataException Ошибка чтения строки
     */
    public String readLine() throws ClientDataException {
        try {
            final String line = currentReader.readLine();
            if (line == null) {
                throw new ClientNoDataException("данные закончились");
            }
            return line;
        } catch (IOException e) {
            throw new ClientDataException("не удалось прочитать данные");
        }
    }

    /**
     * Метод для закрытия всех потоков ввода.
     */
    public void close() {
        for (InputStream inputStream : inputStreams.subList(1, inputStreams.size())) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    logger.logError("неожиданная ошибка при закрытии потока чтения");
                }
            }
        }
    }

    private void closeLast() {
        try {
            if (this.inputStreams.size() > 1) {
                this.currentReader.close();
            }
        } catch (IOException e) {
            this.logger.logError("возникла неожиданная проблема при закрытии потока");
        }
    }
}
