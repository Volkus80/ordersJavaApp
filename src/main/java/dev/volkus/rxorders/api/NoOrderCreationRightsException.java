package dev.volkus.rxorders.api;

import java.util.Optional;

/**
 * @author Vladimir Kazakov
 */
public class NoOrderCreationRightsException extends ApiException{
    private String apiExMessage;
    public NoOrderCreationRightsException() {
        apiExMessage = "Не достаточно прав для создания заказа";
    }

    public NoOrderCreationRightsException(String message) {
        super(message);
    }


}
