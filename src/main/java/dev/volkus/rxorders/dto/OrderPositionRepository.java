package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.OrderPosition;
import org.springframework.data.repository.CrudRepository;

public interface OrderPositionRepository extends CrudRepository<OrderPosition, Integer> {
}
