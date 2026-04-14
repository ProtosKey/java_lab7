package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;
import shared.domain.StudyGroup;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class UpdateRequest extends Request {
    private final int id;
    private final StudyGroup studyGroup;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param id ID учебной группы
     * @param studyGroup Учебная группа
     */
    public UpdateRequest(int id, StudyGroup studyGroup) {
        super(CommandType.UPDATE);
        this.id = id;
        this.studyGroup = studyGroup;
    }

    /**
     * Геттер для поля.
     *
     * @return ID учебной группы
     */
    public int getId() {
        return this.id;
    }

    /**
     * Геттер для поля.
     *
     * @return Учебная группа
     */
    public StudyGroup getStudyGroup() {
        return this.studyGroup;
    }
}
