package client.network;

import client.exceptions.ClientNetworkException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/**
 * Класс для чтения и отправки данные серверу.
 *
 * @author rinat
 */
public class ServerDataHandler {
    private static final int INT_SIZE = Integer.BYTES;
    private static final int MIN_SIZE = 0;
    private final int maxSize;
    private final int timeouts;

    /**
     * Конструктор класса.
     *
     * @param maxSize Максимальный размер сообщения
     * @param timeouts Задержка
     */
    public ServerDataHandler(int maxSize, int timeouts) {
        this.maxSize = maxSize;
        this.timeouts = timeouts;
    }

    /**
     * Метод для отправки данных на сервер.
     *
     * @param outputStream Поток для отправки данных
     * @param data Данные для отправки
     * @throws ClientNetworkException Ошибка сети или записи
     */
    public void writeData(OutputStream outputStream, byte[] data) throws ClientNetworkException {
        writeFully(outputStream, data);
    }

    private void writeFully(OutputStream outputStream, byte[] data) throws ClientNetworkException {
        try {
            outputStream.write(data);
            outputStream.flush();
        } catch (IOException e) {
            throw new ClientNetworkException("неожиданная ошибка при записи данных");
        }
    }

    /**
     * Метод для чтения ответа сервера.
     *
     * @param inputStream Поток для чтения
     * @return Полученные данные
     * @throws ClientNetworkException Ошибка сети или чтения
     */
    public byte[] readServerData(InputStream inputStream) throws ClientNetworkException {
        final int size = ByteBuffer.wrap(readFully(inputStream, INT_SIZE)).getInt();
        return readFully(inputStream, size);
    }

    private byte[] readFully(InputStream inputStream, int size) throws ClientNetworkException {
        if (size <= MIN_SIZE || size > maxSize) {
            throw new ClientNetworkException("некорректный размер: " + size);
        }
        final byte[] buffer = new byte[size];
        int totalRead = 0;
        final long startTime = System.currentTimeMillis();
        try {
            while (totalRead < size) {
                if (System.currentTimeMillis() - startTime > timeouts) {
                    throw new ClientNetworkException("не удалось получить полное сообщение");
                }

                final int bytesRead = inputStream.read(buffer, totalRead, size - totalRead);
                if (bytesRead == -1) {
                    throw new ClientNetworkException("соединение закрыто до получения всех данных");
                }
                totalRead += bytesRead;
            }
            return buffer;
        } catch (IOException e) {
            throw new ClientNetworkException("неожиданная ошибка чтения данных");
        }
    }
}
