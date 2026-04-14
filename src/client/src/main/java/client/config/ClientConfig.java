package client.config;

import config.application.Config;

/**
 * Класс-конфиг клиентского приложения.
 *
 * @param port Порт сервера
 * @param host Адрес сервера
 * @param timeouts Задержка при ожидании ответа
 * @param size Размер истории
 * @param buildSize Количество попыток для строителя
 * @param maxSizePacket Максимальный размер пакета
 */
public record ClientConfig(int port, String host, int timeouts, int size,
                           int buildSize, int maxSizePacket) implements Config {
}
