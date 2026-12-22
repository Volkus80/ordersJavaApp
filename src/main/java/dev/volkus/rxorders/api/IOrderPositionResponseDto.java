package dev.volkus.rxorders.api;

import dev.volkus.rxorders.models.OrderPosition;

public interface IOrderPositionResponseDto {
    IOrderPositionResponseDto create(OrderPosition position);
}
