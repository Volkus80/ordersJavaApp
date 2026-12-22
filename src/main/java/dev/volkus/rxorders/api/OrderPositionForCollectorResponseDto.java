package dev.volkus.rxorders.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.volkus.rxorders.models.OrderPosition;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author Vladimir Kazakov
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderPositionForCollectorResponseDto implements IOrderPositionResponseDto{

    private int id;

    private BigDecimal totalQuantity;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal collectedQuantity;

    private IOrderPositionProduct product;

    @Override
    public IOrderPositionResponseDto create(OrderPosition position) {
        IOrderPositionProduct product = new OrderPositionProductForCollector().create(position.getProduct());
        OrderPositionForCollectorResponseDto orderPosition =
                OrderPositionForCollectorResponseDto.builder()
                        .id(position.getId())
                        .totalQuantity(position.getQuantity())
                        .collectedQuantity(position.getCollectedQuantity())
                        .product(product)
                        .build();
        return orderPosition;
    }
}
