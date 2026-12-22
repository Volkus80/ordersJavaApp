package dev.volkus.rxorders.api;

import dev.volkus.rxorders.models.Product;

public interface IOrderPositionProduct {
    IOrderPositionProduct create(Product product);
}
