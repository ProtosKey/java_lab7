package api.utils;

import java.nio.ByteBuffer;

/**
 * Класс для работы с данными.
 *
 * @author rinat
 */
public class PacketPreparer {
    private static final int SIZE_INT = Integer.BYTES;

    private PacketPreparer() {
    }

    /**
     * Метод для добавления заголовка к данным.
     *
     * @param data Данные
     * @return Данные с заголовком
     */
    public static byte[] addHeader(byte[] data) {
        final ByteBuffer buffer = ByteBuffer.allocate(SIZE_INT + data.length);
        buffer.putInt(data.length);
        buffer.put(data);
        return buffer.array();
    }
}
