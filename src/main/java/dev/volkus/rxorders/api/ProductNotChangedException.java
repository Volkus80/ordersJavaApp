package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ProductNotChangedException extends RuntimeException{
    public ProductNotChangedException(String message) {
        super(message);
    }
}
