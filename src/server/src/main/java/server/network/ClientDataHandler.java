package server.network;

import api.exceptions.ApiPacketException;
import api.utils.PacketPreparer;
import api.utils.SerializationUnit;
import core.protocol.Response;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import server.exceptions.ServerClientException;
import server.exceptions.ServerNetworkException;

/**
 * Класс, принимающий данные клиенту и отправляющий ответ сервера.
 *
 * @param timeouts Задержка при приеме/отправке
 * @author rinat
 */
public record ClientDataHandler(int timeouts) {
    private static final int SLEEP_TIME = 4;
    private static final int INT_SIZE = Integer.BYTES;
    private static final int MAX_MESSAGE_SIZE = 10 * 1024 * 1024;

    /**
     * Метод для чтения данных с канала.
     *
     * @param channel Канал для чтения данных
     * @return Сообщение клиента без заголовка
     * @throws ServerNetworkException Ошибка сети
     * @throws ServerClientException  Клиент отключился
     */
    public byte[] readData(SocketChannel channel)
            throws ServerNetworkException, ServerClientException {
        final ByteBuffer sizeBuffer = ByteBuffer.allocate(INT_SIZE);
        readFully(sizeBuffer, channel);
        final int messageSize = sizeBuffer.getInt(0);
        if (messageSize <= 0 || messageSize > MAX_MESSAGE_SIZE) {
            throw new ServerNetworkException(String.format("недопустимый размер сообщения: %d байт",
                    messageSize));
        }
        final ByteBuffer dataBuffer = ByteBuffer.allocate(messageSize);
        readFully(dataBuffer, channel);
        return dataBuffer.array();
    }

    private void readFully(ByteBuffer buffer, SocketChannel channel)
            throws ServerNetworkException, ServerClientException {
        final long startTime = System.currentTimeMillis();
        int bytesRead;
        try {
            while (buffer.hasRemaining()) {
                if (System.currentTimeMillis() - startTime > timeouts) {
                    throw new ServerNetworkException("таймаут чтения данных");
                }
                bytesRead = channel.read(buffer);
                if (bytesRead == -1) {
                    throw new ServerClientException("соединение закрыто удаленной стороной");
                }
                if (bytesRead == 0) {
                    try {
                        Thread.sleep(SLEEP_TIME);
                    } catch (InterruptedException ignored) {
                    }
                }
            }
        } catch (IOException e) {
            throw new ServerNetworkException("неожиданная ошибка чтения");
        }
    }

    /**
     * Метод для отправки десериализованного ответа клиенту.
     *
     * @param channel Канал для отправки
     * @param response Десериализованный ответ клиенту
     * @return Результат метода
     * @throws ServerNetworkException Ошибка сети
     * @throws ServerClientException Клиент отключился
     */
    public String sendResponse(SocketChannel channel, Response response)
            throws ServerNetworkException, ServerClientException {
        try {
            final ByteBuffer data = ByteBuffer.wrap(PacketPreparer.addHeader(
                    SerializationUnit.encodeResponse(response)));
            return writeFully(data, channel);
        } catch (ApiPacketException e) {
            throw new ServerNetworkException("Ошибка сериализации/отправки: " + e.getMessage());
        }
    }

    private String writeFully(ByteBuffer data, SocketChannel channel)
            throws ServerNetworkException, ServerClientException {
        final long startTime = System.currentTimeMillis();
        final int size = data.limit();
        int bytesWritten;

        try {
            while (data.hasRemaining()) {
                if (System.currentTimeMillis() - startTime > timeouts) {
                    throw new ServerNetworkException("таймаут записи данных");
                }
                bytesWritten = channel.write(data);
                if (bytesWritten == -1) {
                    throw new ServerClientException("соединение закрыто удаленной стороной");
                }
                if (bytesWritten == 0) {
                    try {
                        Thread.sleep(SLEEP_TIME);
                    } catch (InterruptedException ignored) {
                    }
                }
            }
            return String.format("Клиенту отправлено %d байт", size);
        } catch (IOException e) {
            throw new ServerNetworkException("неожиданная ошибка записи");
        }
    }
}
