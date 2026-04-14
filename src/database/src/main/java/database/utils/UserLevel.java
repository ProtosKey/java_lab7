package database.utils;

import database.exceptions.DataBaseDataException;

/**
 * Класс уровня пользователя.
 *
 * @author rinat
 */
public enum UserLevel {
    NEW(0),
    CHECK(1),
    STANDARD(2),
    ADMIN(3),
    SERVER(4);

    private final int level;

    UserLevel(int level) {
        this.level = level;
    }

    /**
     * Геттер для поля.
     *
     * @return Уровень доступа
     */
    public int getLevel() {
        return level;
    }

    /**
     * Метод для проверки уровня доступа.
     *
     * @param userLevel Требуемый уровень
     * @return Достаточно ли
     */
    public boolean isEnough(UserLevel userLevel) {
        return level >= userLevel.getLevel();
    }

    /**
     * Метод для получения уровня доступа.
     *
     * @param id ID уровня доступа
     * @return Уровень доступа
     * @throws DataBaseDataException Недопустимый ID
     */
    public static UserLevel fromId(int id) throws DataBaseDataException {
        if (id < 1 || id >= UserLevel.values().length - 1) {
            throw new DataBaseDataException("недопустимый ID уровня доступа");
        }
        return UserLevel.values()[id];
    }
}
