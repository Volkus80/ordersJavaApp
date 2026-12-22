package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ApiException extends RuntimeException {
    private String apiExMessage;
    public ApiException() {
    }

    public ApiException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        if(getMessage() == null) {
            return apiExMessage;
        } else {
            return super.getMessage();
        }
    }
}
