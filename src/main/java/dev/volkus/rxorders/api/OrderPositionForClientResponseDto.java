package dev.volkus.rxorders.api;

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
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderPositionForClientResponseDto implements IOrderPositionResponseDto {
    private int id;
    private BigDecimal totalQuantity;
    private BigDecimal totalSum;
    private IOrderPositionProduct product;


    @Override
    public IOrderPositionResponseDto create(OrderPosition position) {
        IOrderPositionProduct positionProduct = new OrderPositionProductForClient().create(position.getProduct());
        return OrderPositionForClientResponseDto.builder()
                .id(position.getId())
                .totalQuantity(position.getQuantity())
                .totalSum(position.getSum())
                .product(positionProduct)
                .build();
    }
}
