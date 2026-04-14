package server.rules;

import java.time.LocalDateTime;
import java.util.Set;
import server.processor.CollectionService;
import shared.domain.StudyGroup;
import shared.exceptions.SharedValidatorException;
import shared.rules.StudyGroupValidator;
import shared.rules.Validator;

/**
 * Класс для проверки состояния менеджера коллекции {@link CollectionService}.
 *
 * @author rinat
 */
public class CollectionValidator implements Validator<CollectionService> {
    private static final Validator<StudyGroup> STUDY_GROUP_VALIDATOR = new StudyGroupValidator();

    /**
     * Метод для проверки состояния.
     *
     * @param service Объект класса для проверки
     * @throws SharedValidatorException Неверное состояние
     */
    @Override
    public void validate(CollectionService service) throws SharedValidatorException {
        validateService(service);
        validateTime(service.getTimeCreated());
        validateStorage(service.getStorage());
    }

    private void validateService(CollectionService service) throws SharedValidatorException {
        if (service == null) {
            throw new SharedValidatorException("менеджер не может быть null");
        }
    }

    private void validateTime(LocalDateTime time) throws SharedValidatorException {
        if (time == null) {
            throw new SharedValidatorException("время создания не может быть null");
        }
        if (time.isAfter(LocalDateTime.now())) {
            throw new SharedValidatorException("время создания не может быть в будущем");
        }
    }

    private void validateStorage(Set<StudyGroup> storage) throws SharedValidatorException {
        if (storage == null) {
            throw new SharedValidatorException("коллекция не может быть null");
        }
        if (storage.stream().map(StudyGroup::getId).distinct().count() != storage.size()) {
            throw new SharedValidatorException("ID неуникальны");
        }
        for (StudyGroup group : storage) {
            STUDY_GROUP_VALIDATOR.validate(group);
        }
    }
}
