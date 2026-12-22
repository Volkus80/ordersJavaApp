package dev.volkus.rxorders.services;

import dev.volkus.rxorders.api.*;
import dev.volkus.rxorders.dto.*;
import dev.volkus.rxorders.models.*;
import dev.volkus.rxorders.utils.ValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Vladimir Kazakov
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderPositionRepository orderPositionRepository;
    private final OrderStatusRepository orderStatusRepository;
    private final OrderPriorityRepository orderPriorityRepository;
    private final ProductRepository productRepository;
    private final UsersRepository usersRepository;
    private final ValidationService validationService;

    public List<OrderResponseDto> getOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(o -> createDto(o)).collect(Collectors.toList());

    }

    public OrderResponseDto getOrder(int id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotExistException("Заказа не существует"));
        return createDto(order);
    }

    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto, BindingResult bindingResult) {
        System.out.println(orderRequestDto);
        validationService.throwIfError(bindingResult, (errMessage) -> new OrderNotCreatedException("Заказ не создан. " + errMessage));
        String userLogin = orderRequestDto.getLogin();
        User user = usersRepository.findUserByLogin(userLogin).orElseThrow(() -> new UserNotExistsException("Не верный запрос"));

        if(!user.getRoleName().equals("client")) {
            throw new NoOrderCreationRightsException();
        }

        OrderStatus orderStatus = orderStatusRepository.findByName("pending")
                .orElseThrow(() -> new OrderStatusNotExitsException("Статуса pending не существует"));

        OrderPriority orderPriority = orderPriorityRepository.findByName("low")
                .orElseThrow(() -> new OrderStatusNotExitsException("Приоритета low не существует"));

        Order order = Order.builder()
                .sum(new BigDecimal(String.valueOf(orderRequestDto.getSum())))
                .isPayed(false)
                .clientRef(user)
                .statusRef(orderStatus)
                .creationDate(Instant.now())
                .deadline(Instant.now().plus(Duration.ofDays(3l)))
                .priorityRef(orderPriority)
                .build();

        final Order savedOrder = orderRepository.save(order);

        List<OrderPosition> positions = orderRequestDto.getPositions()
                .stream().map(pos -> createPosition(pos, savedOrder)).collect(Collectors.toList());

        orderPositionRepository.saveAll(positions);
        Order finalOrder = orderRepository.findById(order.getId()).orElseThrow(OrderNotCreatedException::new);
        return createDto(finalOrder);
    }


    private OrderPosition createPosition(OrderPositionRequestDto pos, Order savedOrder) {
        String productCode = pos.getProductCode();
        BigDecimal quantity = new BigDecimal(String.valueOf(pos.getQuantity()));
        BigDecimal sum = new BigDecimal(String.valueOf(pos.getSum()));
        if(!productRepository.existsByCode(productCode)) {
            throw new ProductNotExistsException(String.format("Товара с кодом %s не существует", productCode));
        }

        int res = productRepository.decreaseProductQuantity(productCode, quantity);
        if(res == 0) {
            throw new ProductNotEnoughException(String.format("Товара с кодом %s не достаточно для заказа", productCode));
        }

        Product product = productRepository.findProductByCode(productCode)
                .orElseThrow(() -> new ProductNotExistsException(String.format("Товара с кодом %s не существует", productCode)));

        OrderPosition orderPosition = OrderPosition.builder()
                .order(savedOrder)
                .product(product)
                .quantity(quantity)
                .sum(sum)
                .collectedQuantity(BigDecimal.ZERO)
                .build();

        return orderPosition;
    }

    private OrderResponseDto createDto(Order order) {
        User user = order.getClientRef();
        UserResponseDto userDto = new UserResponseDto(user.getName(), user.getLogin(), user.getRoleName());
        List<IOrderPositionResponseDto> positions = order.getOrderPositions().stream()
                .map(pos -> orderPositionDtoFactory(user.getRoleName()).create(pos))
                .collect(Collectors.toList());
        return new OrderResponseDto(
                order.getId(),
                order.getStatus(),
                order.getPriority(),
                userDto,
                order.getCreationDate(),
                order.getDeadline(),
                positions,
                order.getSum()
                );
    }

    private IOrderPositionResponseDto orderPositionDtoFactory(String userRole) {
        if(userRole.equals("client")) {
            return new OrderPositionForClientResponseDto();
        } else {
            return new OrderPositionForCollectorResponseDto();
        }
    }


}
