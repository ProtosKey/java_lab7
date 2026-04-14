package server.processor;

import database.exceptions.DataBaseException;
import database.processor.DataBaseFacade;
import database.utils.UserLevel;
import java.net.InetSocketAddress;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import server.exceptions.ServerAuthenticationException;

/**
 * Менеджер для аутентификации.
 *
 * @author rinat
 */
public class LoginManager {
    private final ConcurrentMap<InetSocketAddress, String> tokens;
    private final ConcurrentMap<String, User> loggedUsers;
    private final DataBaseFacade dataBaseFacade;

    /**
     * Конструктор класса.
     *
     * @param dataBaseFacade Фасад для БД
     */
    public LoginManager(DataBaseFacade dataBaseFacade) {
        this.tokens = new ConcurrentHashMap<>();
        this.loggedUsers = new ConcurrentHashMap<>();
        this.dataBaseFacade = dataBaseFacade;
    }

    /**
     * Добавить клиента.
     *
     * @param clientAddress Адрес клиента
     * @throws ServerAuthenticationException Не удалось
     */
    public void addClient(InetSocketAddress clientAddress) throws ServerAuthenticationException {
        if (tokens.containsKey(clientAddress)) {
            throw new ServerAuthenticationException("с этого адреса уже был произведен вход");
        }
        tokens.put(clientAddress, generateToken());
    }

    /**
     * Удалить клиента.
     *
     * @param clientAddress Адрес клиента
     */
    public void removeClient(InetSocketAddress clientAddress) {
        final String token = tokens.get(clientAddress);
        if (token != null) {
            loggedUsers.remove(token);
        }
        tokens.remove(clientAddress);
    }

    private String generateToken() {
        return UUID.randomUUID().toString();
    }

    /**
     * Геттер для поля.
     *
     * @param clientAddress Адрес клиента
     * @return Имя клиента
     * @throws ServerAuthenticationException Не удалось
     */
    public String getUserName(InetSocketAddress clientAddress)
            throws ServerAuthenticationException {
        final String token = getTokenByAddress(clientAddress);
        final User name = loggedUsers.get(token);
        if (name == null) {
            return "guest";
        } else {
            return name.username;
        }
    }

    /**
     * Удалить пользователя.
     *
     * @param username Имя пользователя
     * @return Результат
     * @throws ServerAuthenticationException Не удалось
     */
    public String deleteUser(String username) throws ServerAuthenticationException {
        try {
            dataBaseFacade.deleteUser(username);
            return String.format("Пользователь %s удален", username);
        } catch (DataBaseException e) {
            throw new ServerAuthenticationException(e.getMessage());
        }
    }

    /**
     * Вывод всех пользователей.
     *
     * @return Результат
     * @throws ServerAuthenticationException Не удалось
     */
    public String users() throws ServerAuthenticationException {
        try {
            return dataBaseFacade.users();
        } catch (DataBaseException e) {
            throw new ServerAuthenticationException(e.getMessage());
        }
    }

    /**
     * Аутентификация пользователя.
     *
     * @param clientAddress Адрес пользователя
     * @param user Имя
     * @param password Пароль
     * @return Вывод
     * @throws ServerAuthenticationException Не удалось
     */
    public String login(InetSocketAddress clientAddress, String user, String password)
            throws ServerAuthenticationException {
        final String token = getTokenByAddress(clientAddress);
        final UserLevel userLevel;
        try {
            userLevel = dataBaseFacade.checkUser(user, password);
        } catch (DataBaseException e) {
            throw new ServerAuthenticationException(e.getMessage());
        }
        loggedUsers.put(token, new User(user, userLevel));
        return String.format("Пользователь %s вошел в свой аккаунт", user);
    }

    /**
     * Регистрация пользователя.
     *
     * @param clientAddress Адрес
     * @param username Имя
     * @param password Пароль
     * @return Вывод
     * @throws ServerAuthenticationException Ошибка
     */
    public String register(InetSocketAddress clientAddress, String username, String password)
            throws ServerAuthenticationException {
        getTokenByAddress(clientAddress);
        try {
            dataBaseFacade.addUser(username, password);
        } catch (DataBaseException e) {
            throw new ServerAuthenticationException(e.getMessage());
        }
        return String.format("Пользователь %s добавлен", username);
    }

    /**
     * Изменение пользователя.
     *
     * @param clientAddress Адрес
     * @param user Имя
     * @param userLevel Уровень доступа
     * @return Вывод
     * @throws ServerAuthenticationException Не удалось
     */
    public String change(InetSocketAddress clientAddress, String user, UserLevel userLevel)
            throws ServerAuthenticationException {
        getTokenByAddress(clientAddress);
        try {
            dataBaseFacade.changeUser(user, userLevel);
        } catch (DataBaseException e) {
            throw new ServerAuthenticationException(e.getMessage());
        }
        return String.format("Пользователь %s изменен", user);
    }

    /**
     * Метод для выхода.
     *
     * @param clientAddress Адрес пользователя
     * @return Вывод
     * @throws ServerAuthenticationException Не удалось
     */
    public String logout(InetSocketAddress clientAddress) throws ServerAuthenticationException {
        final String token = getTokenByAddress(clientAddress);
        loggedUsers.remove(token);
        return "Выход из аккаунта";
    }

    private String getTokenByAddress(InetSocketAddress clientAddress)
            throws ServerAuthenticationException {
        final String token = tokens.get(clientAddress);
        if (token == null) {
            throw new ServerAuthenticationException("неопознанный адрес");
        }
        return token;
    }

    /**
     * Геттер для поля.
     *
     * @param clientAddress Адрес пользователя
     * @return Уровень доступа
     * @throws ServerAuthenticationException Не удалось
     */
    public UserLevel getUserLevel(InetSocketAddress clientAddress)
            throws ServerAuthenticationException {
        final String token = tokens.get(clientAddress);
        if (token == null) {
            throw new ServerAuthenticationException("неопознанный адрес");
        }
        final User user = this.loggedUsers.get(token);
        if (user == null) {
            return UserLevel.NEW;
        } else {
            return user.userLevel();
        }
    }

    private record User(String username, UserLevel userLevel) {}
}
