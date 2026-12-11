package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ProductExistsException extends RuntimeException{
    public ProductExistsException(String message) {
        super(message);
    }
}
