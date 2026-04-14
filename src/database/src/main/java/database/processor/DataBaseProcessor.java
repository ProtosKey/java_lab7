package database.processor;

import database.entities.CoordinatesEntity;
import database.entities.LocationEntity;
import database.entities.PersonEntity;
import database.entities.StudyGroupEntity;
import database.exceptions.DataBaseConnectionException;
import database.exceptions.DataBaseDataException;
import database.exceptions.DataBaseException;
import database.mappers.Mapper;
import database.utils.SqlString;
import database.utils.UserLevel;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import shared.domain.Coordinates;
import shared.domain.Location;
import shared.domain.Person;
import shared.domain.StudyGroup;

/**
 * Класс для работы с БД.
 *
 * @author rinat
 */
public class DataBaseProcessor {
    private static final int TIMEOUT = 10;
    private static final int NINE = 9;
    private static final int EIGHT = 8;
    private static final int SEVEN = 7;
    private static final int SIX = 6;
    private static final int FIVE = 5;
    private static final int FOUR = 4;
    private static final int THREE = 3;
    private static final int TWO = 2;
    private static final int ONE = 1;
    private final Mapper<Coordinates, CoordinatesEntity> coordinatesMapper;
    private final Mapper<Location, LocationEntity> locationMapper;
    private final Mapper<Person, PersonEntity> personMapper;
    private final Mapper<StudyGroup, StudyGroupEntity> studyGroupMapper;
    private Connection connection;

    /**
     * Конструктор класса.
     *
     * @param connection Соединение с БД
     * @param coordinatesMapper Координаты
     * @param locationMapper Локации
     * @param personMapper Люди
     * @param studyGroupMapper Учебные группы
     */
    public DataBaseProcessor(Connection connection,
                             Mapper<Coordinates, CoordinatesEntity> coordinatesMapper,
                             Mapper<Location, LocationEntity> locationMapper,
                             Mapper<Person, PersonEntity> personMapper,
                             Mapper<StudyGroup, StudyGroupEntity> studyGroupMapper) {
        this.connection = connection;
        this.coordinatesMapper = coordinatesMapper;
        this.locationMapper = locationMapper;
        this.personMapper = personMapper;
        this.studyGroupMapper = studyGroupMapper;
    }

    /**
     * Метод по сохранению учебной группы.
     *
     * @param studyGroup Учебная группа
     * @param username Имя пользователя
     * @return ID учебной группы
     * @throws DataBaseException Ошибка соединения
     */
    public int saveStudyGroup(StudyGroup studyGroup, String username)
            throws DataBaseException {
        try {
            try {
                connection.setAutoCommit(false);

                final CoordinatesEntity coordinatesEntity = coordinatesMapper
                        .mapToDataBase(studyGroup.getCoordinates());
                final int coordinatesId = saveCoordinates(coordinatesEntity);
                final LocationEntity locationEntity = locationMapper
                        .mapToDataBase(studyGroup.getGroupAdmin().getLocation());
                final int locationId = saveLocation(locationEntity);
                final PersonEntity personEntity = personMapper
                        .mapToDataBase(studyGroup.getGroupAdmin());
                final int personId = savePerson(personEntity, locationId);
                final StudyGroupEntity studyGroupEntity = studyGroupMapper
                        .mapToDataBase(studyGroup);
                final int studyGroupId = saveStudyGroupEntity(studyGroupEntity, coordinatesId,
                        personId, username);
                connection.commit();
                return studyGroupId;
            } catch (SQLException e) {
                connection.rollback();
                throw new DataBaseDataException("не удалось сохранить в БД");
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось отменить транзакцию");
        }
    }

    private int saveLocation(LocationEntity location) throws DataBaseDataException {
        try (PreparedStatement stmt =
                     connection.prepareStatement(SqlString.ADD_LOCATION.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setFloat(ONE, location.getXvalue());
            stmt.setFloat(TWO, location.getYvalue());
            stmt.setFloat(THREE, location.getZvalue());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(ONE);
                }
            }
            throw new DataBaseDataException("не был получен ответ");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new DataBaseDataException("не удалось сохранить location");
        }
    }

    private int saveCoordinates(CoordinatesEntity coordinates) throws DataBaseConnectionException {
        try (PreparedStatement stmt =
                     connection.prepareStatement(SqlString.ADD_COORDINATES.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setInt(ONE, coordinates.getXvalue());
            stmt.setFloat(TWO, coordinates.getYvalue());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(ONE);
                }
            }
            throw new DataBaseConnectionException("не был получен ответ");
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось сохранить coordinates");
        }
    }

    private int savePerson(PersonEntity person, int locationId) throws DataBaseConnectionException {
        try (PreparedStatement stmt =
                     connection.prepareStatement(SqlString.ADD_PERSON.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setString(ONE, person.getName());
            stmt.setDate(TWO, new Date(person.getBirthday().getTime()));
            stmt.setInt(THREE, person.getWeight());
            final String passportId = person.getPassportId();
            if (passportId == null) {
                stmt.setNull(FOUR, Types.VARCHAR);
            } else {
                stmt.setString(FOUR, passportId);
            }
            stmt.setInt(FIVE, locationId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(ONE);
                }
            }
            throw new DataBaseConnectionException("не был получен ответ");
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось сохранить person");
        }
    }

    private int saveStudyGroupEntity(StudyGroupEntity studyGroup,
                                     int coordinatesId, int personId,
                                     String username)
            throws DataBaseConnectionException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.ADD_STUDY.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setString(ONE, studyGroup.getName());
            stmt.setInt(TWO, coordinatesId);
            stmt.setTimestamp(THREE, studyGroup.getCreationDate());
            stmt.setInt(FOUR, studyGroup.getStudentsCount());
            final Long expelled = studyGroup.getShouldBeExpelled();
            if (expelled == null) {
                stmt.setNull(FIVE, Types.BIGINT);
            } else {
                stmt.setLong(FIVE, expelled);
            }
            stmt.setString(SIX, studyGroup.getFormOfEducation());
            stmt.setString(SEVEN, studyGroup.getSemesterEnum());
            stmt.setInt(EIGHT, personId);
            stmt.setString(NINE, username);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
            throw new DataBaseConnectionException("не был получен ответ");
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось сохранить studyGroup");
        }
    }

    /**
     * Метод для очистки всей БД.
     *
     * @throws DataBaseConnectionException Не удалось
     */
    public void clearDomain() throws DataBaseConnectionException {
        try (PreparedStatement stmt =
                     connection.prepareStatement(SqlString.CLEAR_DOMAIN.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.execute();
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось очистить");
        }
    }

    /**
     * Удаляет учебную группу.
     *
     * @param id ID учебной группы
     * @throws DataBaseException Не удалось удалить
     */
    public void removeStudyGroup(int id) throws DataBaseException {
        try {
            try {
                connection.setAutoCommit(false);
                removeStudyGroupEntity(id);
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw new DataBaseConnectionException("не удалось удалить из БД");
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось отменить транзакцию");
        }
    }

    private void removeStudyGroupEntity(int id) throws DataBaseException {
        try (PreparedStatement stmt =
                     connection.prepareStatement(SqlString.REMOVE_STUDY.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setInt(ONE, id);

            final int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DataBaseDataException("такой ID отсутствует");
            }
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось удалить учебную группу");
        }
    }

    /**
     * Получить всю коллекцию.
     *
     * @return Все учебные группы
     * @throws DataBaseException Не удалось получить все данные
     */
    public List<StudyGroup> getAllStudyGroups() throws DataBaseException {
        final List<StudyGroup> result = new ArrayList<>();

        try (PreparedStatement stmt = connection.prepareStatement(SqlString.GET_DOMAIN.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    final StudyGroup studyGroup = executeData(rs);
                    result.add(studyGroup);
                }
            }
        } catch (SQLException e) {
            throw new DataBaseConnectionException(e.getMessage());
        }
        return result;
    }

    private StudyGroup executeData(ResultSet rs) throws DataBaseDataException {
        try {
            final StudyGroupEntity studyGroupEntity = new StudyGroupEntity();
            studyGroupEntity.setId(rs.getInt("id_study_group"));
            studyGroupEntity.setName(rs.getString("group_name"));
            studyGroupEntity.setCreationDate(rs.getTimestamp("creation_date"));
            studyGroupEntity.setStudentsCount(rs.getInt("students_count"));
            studyGroupEntity.setShouldBeExpelled(rs.getObject("should_be_expelled", Long.class));
            studyGroupEntity.setFormOfEducation(rs.getString("form_of_education"));
            studyGroupEntity.setSemesterEnum(rs.getString("semester_enum"));
            studyGroupEntity.setUsername(rs.getString("user_created"));

            final PersonEntity personEntity = new PersonEntity();
            personEntity.setName(rs.getString("person_name"));
            personEntity.setBirthday(rs.getDate("birthday"));
            personEntity.setWeight(rs.getInt("weight"));
            personEntity.setPassportId(rs.getString("passport_id"));

            final CoordinatesEntity coordinatesEntity = new CoordinatesEntity();
            coordinatesEntity.setXvalue(rs.getInt("coord_x"));
            coordinatesEntity.setYvalue(rs.getFloat("coord_y"));

            final LocationEntity locationEntity = new LocationEntity();
            locationEntity.setXvalue(rs.getFloat("loc_x"));
            locationEntity.setYvalue(rs.getFloat("loc_y"));
            locationEntity.setZvalue(rs.getFloat("loc_z"));

            final StudyGroup studyGroup = studyGroupMapper.mapFromDataBase(studyGroupEntity);
            final Person person = personMapper.mapFromDataBase(personEntity);
            final Coordinates coordinates = coordinatesMapper.mapFromDataBase(coordinatesEntity);
            final Location location = locationMapper.mapFromDataBase(locationEntity);

            person.setLocation(location);
            studyGroup.setCoordinates(coordinates);
            studyGroup.setGroupAdmin(person);

            return studyGroup;
        } catch (SQLException e) {
            throw new DataBaseDataException("в БД некорректные данные");
        }
    }

    /**
     * Проверка пользователя в БД.
     *
     * @param username Имя пользователя
     * @param passwordHash Хэш-код пароля пользователя
     * @return Уровень доступа
     * @throws DataBaseException Ошибка БД
     */
    public int checkUser(String username, String passwordHash) throws DataBaseException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.CHECK_USER.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setString(ONE, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    final String storedHash = rs.getString("password_hash");
                    if (storedHash.equals(passwordHash)) {
                        return rs.getInt("level");
                    }
                    throw new DataBaseDataException("неверный пароль");
                }
            }
            throw new DataBaseDataException("такой пользователь не найден");
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось проверить пользователя");
        }
    }

    /**
     * Добавление нового пользователя.
     *
     * @param username Имя пользователя
     * @param passwordHash Хэш-пароля
     * @throws DataBaseConnectionException Не удалось добавить пользователя
     */
    public void addUser(String username, String passwordHash) throws DataBaseException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.ADD_USER.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            if (userExists(username)) {
                throw new DataBaseDataException("такой пользователь уже есть");
            }
            stmt.setString(ONE, username);
            stmt.setString(TWO, passwordHash);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось добавить пользователя");
        }
    }

    /**
     * Изменение пользователя.
     *
     * @param username Имя пользователя
     * @param num Новое значение
     * @throws DataBaseConnectionException Не удалось изменить пользователя
     */
    public void changeUser(String username, int num) throws DataBaseException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.CHANGE_USER.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            if (!userExists(username)) {
                throw new DataBaseDataException("такого пользователя нет");
            }
            stmt.setInt(ONE, num);
            stmt.setString(TWO, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось добавить пользователя");
        }
    }

    /**
     * Удаление пользователя.
     *
     * @param username Имя пользователя
     * @throws DataBaseException Не удалось удалить
     */
    public void removeUser(String username) throws DataBaseException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.REMOVE_USER.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            if (!userExists(username)) {
                throw new DataBaseDataException("такого пользователя нет");
            }
            stmt.setString(ONE, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось удалить пользователя");
        }
    }

    /**
     * Метод для получения списка всех пользователей.
     *
     * @return Список пользователей
     * @throws DataBaseException Ошибка БД
     */
    public List<String> showUsers() throws DataBaseException {
        final List<String> users = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(SqlString
                .SELECT_USERS.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    final String username = rs.getString("username");
                    final UserLevel level = UserLevel.fromId(rs.getInt("level"));
                    users.add(username + " (" + level.name() + ")");
                }
            }
            return users;

        } catch (SQLException e) {
            throw new DataBaseConnectionException("Не удалось получить список пользователей");
        }
    }

    /**
     * Смена ID учебной группы.
     *
     * @param oldId Старый ID
     * @param newId Новый ID
     * @throws DataBaseException Не удалось
     */
    public void changeId(int oldId, int newId) throws DataBaseException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.UPDATE.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setInt(ONE, newId);
            stmt.setInt(TWO, oldId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось поменять id");
        }
    }

    private boolean userExists(String username) throws DataBaseConnectionException {
        try (PreparedStatement stmt = connection.prepareStatement(SqlString.USER_EXISTS.getSql())) {
            stmt.setQueryTimeout(TIMEOUT);
            stmt.setString(ONE, username);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new DataBaseConnectionException("не удалось вывести список пользователей");
        }
    }

    void setConnection(Connection connection) {
        closeConnection();
        this.connection = connection;
    }

    /**
     * Метод для закрытия соединения.
     */
    public void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }
}
