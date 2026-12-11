package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ProductNotCreatedException extends RuntimeException {
    public ProductNotCreatedException(String message) {
        super(message);
    }
}
