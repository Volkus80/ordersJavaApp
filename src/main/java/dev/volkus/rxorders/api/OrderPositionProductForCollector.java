package dev.volkus.rxorders.api;

import dev.volkus.rxorders.models.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Vladimir Kazakov
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderPositionProductForCollector implements IOrderPositionProduct{
    private int id;
    private String name;
    private String code;
    private String loc;

    @Override
    public IOrderPositionProduct create(Product product) {
        OrderPositionProductForCollector productForCollector =
                OrderPositionProductForCollector.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .code(product.getCode())
                        .loc(product.getLoc())
                        .build();
        return productForCollector;
    }
}
