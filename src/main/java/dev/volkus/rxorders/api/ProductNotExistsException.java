package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ProductNotExistsException extends RuntimeException{
    public ProductNotExistsException(String message) {
        super(message);
    }
}
