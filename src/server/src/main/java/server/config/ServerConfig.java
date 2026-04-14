package server.config;

import config.application.Config;

/**
 * Конфиг-класс для сервера.
 *
 * @param port Порт для запуска сервера
 * @param path Путь для сохранения файла
 * @param timeouts Время ожидания ответа
 */
public record ServerConfig(int port, String path, int timeouts) implements Config {
}
