package core.rules;

import core.protocol.Response;
import shared.exceptions.SharedValidatorException;
import shared.rules.Validator;

/**
 * Класс для проверки правильности состояния ответа {@link Response}.
 *
 * @author rinat
 */
public class ResponseValidator implements Validator<Response> {
    /**
     * Основной метод для проверки состояния.
     *
     * @param response Ответ для проверки
     * @throws SharedValidatorException Неверное состояние ответа
     */
    @Override
    public void validate(Response response) throws SharedValidatorException {
        validateResponse(response);
        validateMessage(response.getResponse());
    }

    private void validateResponse(Response response) throws SharedValidatorException {
        if (response.getResponse() == null) {
            throw new SharedValidatorException("ответ не может быть null");
        }
    }

    private void validateMessage(String message) throws SharedValidatorException {
        if (message == null || message.isEmpty()) {
            throw new SharedValidatorException("сообщение не может быть пустым");
        }
    }
}
