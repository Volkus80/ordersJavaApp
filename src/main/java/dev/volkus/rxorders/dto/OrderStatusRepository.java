package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.OrderStatus;
import org.springframework.data.repository.Repository;

import java.util.Optional;

public interface OrderStatusRepository extends Repository<OrderStatus, Integer> {
    Optional<OrderStatus> findById(Integer id);
    Optional<OrderStatus> findByName(String name);
}
