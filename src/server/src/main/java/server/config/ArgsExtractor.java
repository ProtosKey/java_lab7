package server.config;

import config.application.Extractor;
import config.exception.ConfigException;

/**
 * Класс для извлечения конфига из аргументов программы.
 *
 * @author rinat
 */
public class ArgsExtractor implements Extractor {
    private static final int TIMEOUTS_NUM = 3;
    private static final int FILE_NUM = 2;
    private static final int PORT_NUM = 1;
    private static final String DEFAULT_FILE = "main.xml";
    private static final int DEFAULT_PORT = 8080;
    private static final int DEFAULT_TIME = 5000;

    /**
     * Метод для извлечения конфига.
     *
     * @param args Аргументы программы
     * @return Конфиг программы
     * @throws ConfigException Неверный формат аргументов
     */
    @Override
    public ServerConfig extract(String[] args) throws ConfigException {
        int port = DEFAULT_PORT;
        if (args.length >= PORT_NUM) {
            port = getInt(args[PORT_NUM - 1]);
        }
        String filename = DEFAULT_FILE;
        if (args.length >= FILE_NUM) {
            filename = args[FILE_NUM - 1];
        }
        int time = DEFAULT_TIME;
        if (args.length >= TIMEOUTS_NUM) {
            time = getInt(args[TIMEOUTS_NUM - 1]);
        }
        if (args.length > TIMEOUTS_NUM) {
            throw new ConfigException("неверный формат аргументов: "
                    + "<port> <filename> <timeout>");
        }
        return new ServerConfig(port, filename, time);
    }

    private static int getInt(String s) throws ConfigException {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            throw new ConfigException(String.format("'%s' должна быть числом", s));
        }
    }
}
