package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class UserRoleNotExistException extends RuntimeException{
    public UserRoleNotExistException(String message) {
        super(message);
    }
}
