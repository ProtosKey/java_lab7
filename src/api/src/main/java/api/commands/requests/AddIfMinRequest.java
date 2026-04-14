package api.commands.requests;

import core.commands.CommandType;
import core.protocol.Request;
import shared.domain.StudyGroup;

/**
 * Запрос на выполнения команды.
 *
 * @author rinat
 */
public class AddIfMinRequest extends Request {
    private final StudyGroup studyGroup;

    /**
     * Конструктор для создания новых объектов.
     *
     * @param studyGroup Учебная группа
     */
    public AddIfMinRequest(StudyGroup studyGroup) {
        super(CommandType.ADD_IF_MIN);
        this.studyGroup = studyGroup;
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
