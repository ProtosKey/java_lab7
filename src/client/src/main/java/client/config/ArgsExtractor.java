package client.config;

import config.application.Extractor;
import config.exception.ConfigException;

/**
 * Класс для извлечения конфига из аргументов.
 *
 * @author rinat
 */
public class ArgsExtractor implements Extractor {
    private static final int MAX_SIZE_NUM = 6;
    private static final int BUILD_NUM = 5;
    private static final int SIZE_NUM = 4;
    private static final int TIMEOUTS_NUM = 3;
    private static final int HOST_NUM = 2;
    private static final int PORT_NUM = 1;
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 8080;
    private static final int DEFAULT_TIME = 5000;
    private static final int DEFAULT_SIZE = 6;
    private static final int DEFAULT_BUILD = 4;
    private static final int DEFAULT_MAX_SIZE = 10_000_000;

    /**
     * Метод для получения конфига.
     *
     * @param args Аргументы программы
     * @return Конфиг-объект
     * @throws ConfigException Неверный формат аргументов
     */
    @Override
    public ClientConfig extract(String[] args) throws ConfigException {
        int port = DEFAULT_PORT;
        if (args.length >= PORT_NUM) {
            port = getInt(args[PORT_NUM - 1]);
        }

        String host = DEFAULT_HOST;
        if (args.length >= HOST_NUM) {
            host = args[HOST_NUM - 1];
        }
        int time = DEFAULT_TIME;
        if (args.length >= TIMEOUTS_NUM) {
            time = getInt(args[TIMEOUTS_NUM - 1]);
        }
        int size = DEFAULT_SIZE;
        if (args.length >= SIZE_NUM) {
            size = getInt(args[SIZE_NUM - 1]);
        }
        int build = DEFAULT_BUILD;
        if (args.length >= BUILD_NUM) {
            build = getInt(args[BUILD_NUM - 1]);
        }
        int maxSize = DEFAULT_MAX_SIZE;
        if (args.length >= MAX_SIZE_NUM) {
            maxSize = getInt(args[MAX_SIZE_NUM - 1]);
        }
        if (args.length > MAX_SIZE_NUM) {
            throw new ConfigException("неверный формат аргументов: "
                    + "<port> <address> <timeout> <history_size> <build_attempts>");
        }
        return new ClientConfig(port, host, time, size, build, maxSize);
    }

    private static int getInt(String s) throws ConfigException {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new ConfigException(String.format("'%s' должна быть числом\nформат аргументов: "
                    + "<port> <address> <timeout> <history_size> <build_attempts>\"", s));
        }
    }
}
