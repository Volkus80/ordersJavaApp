package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class ProductNotEnoughException extends RuntimeException{
    public ProductNotEnoughException(String message) {super(message);}
}
