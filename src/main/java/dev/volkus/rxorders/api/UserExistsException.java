package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class UserExistsException extends RuntimeException{
    public UserExistsException(String message) {
        super(message);
    }
}
