package api.utils;

import api.exceptions.ApiPacketException;
import core.protocol.Request;
import core.protocol.Response;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Класс с методами для сериализации и десериализации запросов и ответов.
 *
 * @author rinat
 */
public class SerializationUnit {
    private SerializationUnit() {
    }

    /**
     * Метод для десеризации запроса.
     *
     * @param data Массив байтов
     * @return Десериализованный запрос
     * @throws ApiPacketException Не удалось десериализовать запрос
     */
    public static Request dencodeRequest(byte[] data) throws ApiPacketException {
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(data);
             ObjectInputStream objectStream = new ObjectInputStream(byteStream)) {
            return (Request) objectStream.readObject();
        } catch (IOException e) {
            throw new ApiPacketException("не удалось десериализовать запрос");
        } catch (ClassNotFoundException e) {
            throw new ApiPacketException("получен неверный формат запроса");
        }
    }

    /**
     * Метод для десеризации ответа.
     *
     * @param data Массив байтов
     * @return Десериализованный ответ
     * @throws ApiPacketException Не удалось десериализовать ответ
     */
    public static Response decodeResponse(byte[] data) throws ApiPacketException {
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(data);
             ObjectInputStream objectStream = new ObjectInputStream(byteStream)) {
            return (Response) objectStream.readObject();
        } catch (IOException e) {
            throw new ApiPacketException("не удалось десериализовать ответ");
        } catch (ClassNotFoundException e) {
            throw new ApiPacketException("получен неверный формат ответа");
        }
    }

    /**
     * Метод для сериализации запроса.
     *
     * @param request Запрос для сериализации
     * @return Массив байтов
     * @throws ApiPacketException Ошибка сериализации
     */
    public static byte[] encodeRequest(Request request) throws ApiPacketException {
        try (ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
             ObjectOutputStream objectStream = new ObjectOutputStream(byteStream)) {
            objectStream.writeObject(request);
            objectStream.flush();
            return byteStream.toByteArray();
        } catch (IOException e) {
            throw new ApiPacketException("не удалось сериализовать запрос");
        }
    }

    /**
     * Метод для сериализации ответа.
     *
     * @param response Ответ для сериализации
     * @return Массив байтов
     * @throws ApiPacketException Ошибка сериализации
     */
    public static byte[] encodeResponse(Response response) throws ApiPacketException {
        try (ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
             ObjectOutputStream objectStream = new ObjectOutputStream(byteStream)) {
            objectStream.writeObject(response);
            objectStream.flush();
            return byteStream.toByteArray();
        } catch (IOException e) {
            throw new ApiPacketException("не удалось сериализовать ответ");
        }
    }
}
