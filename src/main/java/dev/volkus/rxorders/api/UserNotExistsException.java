package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class UserNotExistsException extends RuntimeException{
    public UserNotExistsException(String message) {
        super(message);
    }
}
