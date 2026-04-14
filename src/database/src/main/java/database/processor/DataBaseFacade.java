package database.processor;

import database.exceptions.DataBaseConnectionException;
import database.exceptions.DataBaseException;
import database.mappers.CoordinatesMapper;
import database.mappers.LocationMapper;
import database.mappers.PersonMapper;
import database.mappers.StudyGroupMapper;
import database.utils.HashMaker;
import database.utils.ShaByteHashMaker;
import database.utils.UserLevel;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;
import shared.domain.StudyGroup;
import shared.loggers.Logger;

/**
 * Фасад для удобного взаимодействия с бд.
 *
 * @author rinat
 */
public class DataBaseFacade {
    private static final int MASK = 0xff;
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 100;
    private final Logger logger;
    private final DataBaseProcessor dataBaseProcessor;
    private final HashMaker hashMaker;
    private String url;
    private String user;
    private String password;

    /**
     * Конструктор класса.
     *
     * @param logger Класс для вывода логов
     * @throws DataBaseConnectionException Не удалось соединиться с БД
     */
    public DataBaseFacade(Logger logger) throws DataBaseConnectionException {
        this.logger = logger;
        dataBaseProcessor = new DataBaseProcessor(connectToDatabase(), new CoordinatesMapper(),
                new LocationMapper(), new PersonMapper(), new StudyGroupMapper());
        this.hashMaker = new ShaByteHashMaker();
    }

    private Connection connectToDatabase() throws DataBaseConnectionException {
        try {
            final Properties properties = new Properties();
            try (InputStream input = getClass().getClassLoader()
                    .getResourceAsStream("db.properties")) {
                if (input == null) {
                    throw new DataBaseConnectionException("db.properties not found in resources");
                }
                properties.load(input);
            }

            Class.forName(properties.getProperty("db.driver", "org.postgresql.Driver"));

            url = properties.getProperty("db.url");
            user = properties.getProperty("db.user");
            password = properties.getProperty("db.password");

            if (url == null || user == null || password == null) {
                throw new DataBaseConnectionException("неверный файл с зависимостями");
            }

            final Connection connection = DriverManager.getConnection(url, user, password);
            if (connection.isValid(2)) {
                logger.logMessage("Открыто соединение с БД");
                return connection;
            } else {
                throw new DataBaseConnectionException("не удалось соединиться с бд");
            }
        } catch (ClassNotFoundException e) {
            throw new DataBaseConnectionException("драйвер не найден");
        } catch (IOException e) {
            throw new DataBaseConnectionException("не удалось открыть файл с настройками");
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось соединиться с бд");
        }
    }

    /**
     * Добавить учебную группу.
     *
     * @param studyGroup Учебная группа
     * @param username Имя пользователя
     * @return ID учебной группы
     * @throws DataBaseException Ошибка учебной группы
     */
    public int addStudyGroup(StudyGroup studyGroup, String username)
            throws DataBaseException {
        try {
            return dataBaseProcessor.saveStudyGroup(studyGroup, username);
        } catch (DataBaseConnectionException e) {
            reconnect();
            return dataBaseProcessor.saveStudyGroup(studyGroup, username);
        }
    }

    /**
     * Метод для принудительной смены ID.
     *
     * @param oldId Старый ID
     * @param newId Новый ID
     * @throws DataBaseException Не удалось
     */
    public void changeId(int oldId, int newId) throws DataBaseException {
        try {
            dataBaseProcessor.changeId(oldId, newId);
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.changeId(oldId, newId);
        }
    }

    /**
     * Удаление учебной группы.
     *
     * @param id ID учебной группы
     * @throws DataBaseException Ошибка при удалении
     */
    public void removeStudyGroup(int id)
            throws DataBaseException {
        try {
            dataBaseProcessor.removeStudyGroup(id);
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.removeStudyGroup(id);
        }
    }

    /**
     * Метод для очистки всей учебной группы.
     *
     * @throws DataBaseException Не удалось очистить БД
     */
    public void clear() throws DataBaseException {
        try {
            dataBaseProcessor.clearDomain();
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.clearDomain();
        }
    }

    /**
     * Метод для добавления пользователя.
     *
     * @param username Имя пользователя
     * @param password Пароль
     * @throws DataBaseException Не удалось
     */
    public void addUser(String username, String password)
            throws DataBaseException {
        try {
            final String passwordHash = bytesToHex(hashMaker.makeHash(password));
            dataBaseProcessor.addUser(username, passwordHash);
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.addUser(username, password);
        }
    }

    /**
     * Метод для чтения всей БД.
     *
     * @return Учебные группы
     * @throws DataBaseException Не удалось
     */
    public List<StudyGroup> getDomain() throws DataBaseException {
        try {
            return dataBaseProcessor.getAllStudyGroups();
        } catch (DataBaseConnectionException e) {
            reconnect();
            return dataBaseProcessor.getAllStudyGroups();
        }
    }

    /**
     * Метод для проверки пользователя.
     *
     * @param username Имя пользователя
     * @param password Пароль
     * @return Уровень доступа
     * @throws DataBaseException Не удалось
     */
    public UserLevel checkUser(String username, String password) throws DataBaseException {
        final String passwordHash = bytesToHex(this.hashMaker.makeHash(password));
        int id;
        try {
            id = dataBaseProcessor.checkUser(username, passwordHash);
        } catch (DataBaseConnectionException e) {
            reconnect();
            id = dataBaseProcessor.checkUser(username, passwordHash);
        }
        return UserLevel.fromId(id);
    }

    private String bytesToHex(byte[] bytes) {
        final StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            final String hex = Integer.toHexString(MASK & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    /**
     * Метод по изменению пользователя.
     *
     * @param username Имя пользователя
     * @param userLevel Уровень доступа
     * @throws DataBaseException Не удалось
     */
    public void changeUser(String username, UserLevel userLevel) throws DataBaseException {
        try {
            dataBaseProcessor.changeUser(username, userLevel.getLevel());
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.changeUser(username, userLevel.getLevel());
        }
    }

    /**
     * Удаление пользователя.
     *
     * @param username Имя пользователя
     * @throws DataBaseException Не удалось
     */
    public void deleteUser(String username) throws DataBaseException {
        try {
            dataBaseProcessor.removeUser(username);
        } catch (DataBaseConnectionException e) {
            reconnect();
            dataBaseProcessor.removeUser(username);
        }
    }

    /**
     * Вывести всех пользователей.
     *
     * @return Строка всех пользователей
     * @throws DataBaseException Ошибка БД
     */
    public String users() throws DataBaseException {
        List<String> names;
        try {
            names = dataBaseProcessor.showUsers();
        } catch (DataBaseConnectionException e) {
            reconnect();
            names = dataBaseProcessor.showUsers();
        }
        final var ref = new Object() {
            int counter = 1;
            boolean first = true;
            final StringBuilder builder = new StringBuilder();
        };
        names.forEach(name -> {
            if (ref.first) {
                ref.first = false;
            } else {
                ref.builder.append("\n");
            }
            ref.builder.append(String.format("%d) %s", ref.counter++, name));
        });
        return ref.builder.toString();
    }

    private void reconnect() throws DataBaseConnectionException {
        logger.logError("соединение потеряно");
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                logger.logMessage("Попытка переподключения " + attempt);
                Thread.sleep(RETRY_DELAY_MS * attempt);
                final Connection newConnection = DriverManager.getConnection(url, user, password);
                dataBaseProcessor.setConnection(newConnection);
                if (newConnection.isValid(2)) {
                    logger.logMessage("Удалось повторно подключиться к БД");
                    return;
                }
            } catch (InterruptedException ignored) {
            } catch (SQLException e) {
                throw new DataBaseConnectionException("Не удалось переподключиться к БД");
            }
        }
    }
}
