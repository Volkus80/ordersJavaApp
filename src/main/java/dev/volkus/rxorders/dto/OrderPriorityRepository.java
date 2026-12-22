package dev.volkus.rxorders.dto;


import dev.volkus.rxorders.models.OrderPriority;
import org.springframework.data.repository.Repository;

import java.util.Optional;

/**
 * @author Vladimir Kazakov
 */
public interface OrderPriorityRepository extends Repository<OrderPriority, Integer> {

    Optional<OrderPriority> findById(Integer id);
    Optional<OrderPriority> findByName(String name);
}
