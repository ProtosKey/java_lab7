package database.utils;

/**
 * Класс с шаблонами SQL запросов.
 *
 * @author rinat
 */
public enum SqlString {
    ADD_STUDY("INSERT INTO study_group(name, coordinates, creation_date, students_count, "
            + "should_be_expelled, form_of_education, semester_enum, group_admin, user_created) "
            + "VALUES (?, ?, ?, ?, ?, ?::form_of_education, ?::semester, ?, ?) "
            + "RETURNING id_study_group"),
    REMOVE_STUDY("DELETE FROM study_group "
            + "WHERE id_study_group = ?"),
    ADD_COORDINATES("INSERT INTO coordinates(x_value, y_value) "
            + "VALUES (?, ?) "
            + "RETURNING id_coordinates"),
    ADD_LOCATION("INSERT INTO location(x_value, y_value, z_value) "
            + "VALUES (?, ?, ?) "
            + "RETURNING id_location"),
    ADD_PERSON("INSERT INTO person(name, birthday, weight, passport_id, location_id) "
            + "VALUES (?, ?, ?, ?, ?) "
            + "RETURNING id_person"),
    ADD_USER("INSERT INTO users(username, password_hash, level)"
            + " VALUES (?, ?, 1)"),
    REMOVE_USER("DELETE FROM users WHERE "
            + "username = ?"),
    CHANGE_USER("UPDATE users SET level = ?"
            + " WHERE username = ?  "),
    CLEAR_DOMAIN("TRUNCATE TABLE "
            + "study_group, person, location, coordinates CASCADE"),
    GET_DOMAIN("SELECT "
            + "sg.id_study_group, sg.name as group_name, sg.creation_date, sg.students_count, "
            + "sg.should_be_expelled, sg.form_of_education, sg.semester_enum, sg.user_created, "
            + "c.id_coordinates, c.x_value as coord_x, c.y_value as coord_y, "
            + "p.id_person, p.name as person_name, p.birthday, p.weight, p.passport_id, "
            + "l.id_location, l.x_value as loc_x, l.y_value as loc_y, l.z_value as loc_z "
            + "FROM study_group sg "
            + "JOIN coordinates c ON sg.coordinates = c.id_coordinates "
            + "JOIN person p ON sg.group_admin = p.id_person "
            + "JOIN location l ON p.location_id = l.id_location"),
    CHECK_USER("SELECT password_hash, level FROM users "
            + "WHERE username = ?"),
    SELECT_USERS("SELECT username, level FROM users "
            + "ORDER BY username"),
    USER_EXISTS("SELECT 1 FROM users"
            + " WHERE username = ?"),
    UPDATE("UPDATE study_group SET id_study_group = ? WHERE id_study_group = ?");

    private final String sql;

    SqlString(String sql) {
        this.sql = sql;
    }

    Integer

    /**
     * Геттер для поля.
     *
     * @return Шаблон
     */
    public String getSql() {
        return sql;
    }
}
