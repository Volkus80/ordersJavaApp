package dev.volkus.rxorders.controllers;

import dev.volkus.rxorders.api.OrderRequestDto;
import dev.volkus.rxorders.api.OrderResponseDto;
import dev.volkus.rxorders.models.Order;
import dev.volkus.rxorders.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Vladimir Kazakov
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public List<OrderResponseDto> getOrders() {
        return orderService.getOrders();
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrder(@PathVariable int id) {
        return orderService.getOrder(id);
    }

    @PostMapping
    public OrderResponseDto addOrder(@RequestBody @Valid OrderRequestDto order, BindingResult bindingResult) {
        System.out.println(order);
        return orderService.createOrder(order, bindingResult);
    }

}
