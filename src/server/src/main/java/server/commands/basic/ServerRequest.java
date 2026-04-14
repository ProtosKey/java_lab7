package server.commands.basic;

import core.protocol.Request;
import database.utils.UserLevel;
import java.net.InetSocketAddress;

/**
 * Класс - обертка для запросов клиента.
 *
 * @param request Запрос от пользователя
 * @param userLevel Уровень доступа
 * @param address Адрес пользователя
 * @param name Имя пользователя
 * @author rinat
 */
public record ServerRequest(Request request, UserLevel userLevel,
                            InetSocketAddress address, String name) {
}
