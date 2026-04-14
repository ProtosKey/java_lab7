package core.rules;

import core.commands.CommandType;
import core.protocol.Request;
import shared.exceptions.SharedValidatorException;
import shared.rules.Validator;

/**
 * Класс для проверки правильности состояния запроса {@link Request}.
 *
 * @author rinat
 */
public class RequestValidator implements Validator<Request> {
    /**
     * Основной метод для проверки состояния.
     *
     * @param request Запрос для проверки
     * @throws SharedValidatorException Неверное состояние запроса
     */
    @Override
    public void validate(Request request) throws SharedValidatorException {
        validateRequest(request);
        validateType(request.getType());
    }

    private void validateRequest(Request request) throws SharedValidatorException {
        if (request == null) {
            throw new SharedValidatorException("запрос не может быть null");
        }
    }

    private void validateType(CommandType commandType) throws SharedValidatorException {
        if (commandType == null) {
            throw new SharedValidatorException("тип запроса не может быть пустым");
        }
    }
}
