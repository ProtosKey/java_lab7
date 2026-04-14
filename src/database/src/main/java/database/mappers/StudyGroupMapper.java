package database.mappers;

import database.entities.StudyGroupEntity;
import database.exceptions.DataBaseDataException;
import java.sql.Timestamp;
import shared.domain.FormOfEducation;
import shared.domain.Semester;
import shared.domain.StudyGroup;
import shared.exceptions.SharedEnumException;

/**
 * Класс для подготовки или чтения данных с базы данных.
 *
 * @author rinat
 */
public class StudyGroupMapper implements Mapper<StudyGroup, StudyGroupEntity> {
    /**
     * Стандартный конструктор.
     */
    public StudyGroupMapper() {
    }

    /**
     * Подготовка данных для БД.
     *
     * @param studyGroup Domain объект для подготовки
     * @return Entity объект
     */
    @Override
    public StudyGroupEntity mapToDataBase(StudyGroup studyGroup) {
        final StudyGroupEntity studyGroupEntity = new StudyGroupEntity();
        studyGroupEntity.setId(studyGroup.getId());
        studyGroupEntity.setName(studyGroup.getName());
        studyGroupEntity.setCreationDate(Timestamp.valueOf(studyGroup.getCreationDate()));
        studyGroupEntity.setStudentsCount(studyGroup.getStudentsCount());
        studyGroupEntity.setShouldBeExpelled(studyGroup.getShouldBeExpelled());
        studyGroupEntity.setFormOfEducation(studyGroup.getFormOfEducation().name());
        studyGroupEntity.setSemesterEnum(studyGroup.getSemesterEnum().name());
        studyGroupEntity.setUsername(studyGroup.getUser());
        return studyGroupEntity;
    }

    /**
     * Чтения данных из БД.
     *
     * @param studyGroupEntity Entity объект для чтения
     * @return Domain объект
     * @throws DataBaseDataException Неверный формат данных в БД
     */
    @Override
    public StudyGroup mapFromDataBase(StudyGroupEntity studyGroupEntity)
            throws DataBaseDataException {
        final StudyGroup studyGroup = new StudyGroup();
        studyGroup.setId(studyGroupEntity.getId());
        studyGroup.setName(studyGroupEntity.getName());
        studyGroup.setCreationDate(studyGroupEntity.getCreationDate().toLocalDateTime());
        studyGroup.setStudentsCount(studyGroupEntity.getStudentsCount());
        studyGroup.setShouldBeExpelled(studyGroupEntity.getShouldBeExpelled());
        try {
            final FormOfEducation formOfEducation =
                    FormOfEducation.fromString(studyGroupEntity.getFormOfEducation());
            studyGroup.setFormOfEducation(formOfEducation);
            final Semester semester = Semester.fromString(studyGroupEntity.getSemesterEnum());
            studyGroup.setSemesterEnum(semester);
        } catch (SharedEnumException e) {
            throw new DataBaseDataException(
                    String.format("неверный формат данных в БД: %s", e.getMessage()));
        }
        studyGroup.setUser(studyGroupEntity.getUsername());
        return studyGroup;
    }
}
