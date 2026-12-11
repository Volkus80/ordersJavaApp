package dev.volkus.rxorders.utils;

import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;

import java.util.List;
import java.util.function.Function;

/**
 * @author Vladimir Kazakov
 */
@Component
public class ValidationService {

    public <T extends RuntimeException> void throwIfError(
            BindingResult bindingResult,
            Function<String, T> exceptionFactory )
    {
        if(!bindingResult.hasErrors()) {
            return;
        }

        String errorMessage = createErrorMessage(bindingResult);
        throw exceptionFactory.apply(errorMessage);
    }

    private String createErrorMessage(BindingResult bindingResult) {
        List<ObjectError> errors = bindingResult.getAllErrors();
        String errorMessage = errors.stream()
                .map(ObjectError::getDefaultMessage)
                .reduce("", (acc, message) -> acc.isEmpty() ? message : acc + " " + message);
        return errorMessage;
    }
}
