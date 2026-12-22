package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.Order;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface OrderRepository extends CrudRepository<Order, Integer> {
    @Override
    List<Order> findAll();
}
