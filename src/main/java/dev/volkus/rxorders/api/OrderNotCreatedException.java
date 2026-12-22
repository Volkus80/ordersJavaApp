package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */
public class OrderNotCreatedException extends ApiException {
    private String apiExMessage;

    public OrderNotCreatedException() {
        this.apiExMessage = "Не удалось сохранить заказ";
    }

    public OrderNotCreatedException(String message) {
        super(message);
    }
}
