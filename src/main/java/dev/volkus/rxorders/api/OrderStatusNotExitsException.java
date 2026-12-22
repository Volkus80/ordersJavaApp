package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class OrderStatusNotExitsException extends RuntimeException {
    public OrderStatusNotExitsException(String message) {
        super(message);
    }
}
