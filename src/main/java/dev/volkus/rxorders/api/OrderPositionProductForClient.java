package dev.volkus.rxorders.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import dev.volkus.rxorders.models.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

/**
 * @author Vladimir Kazakov
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderPositionProductForClient implements IOrderPositionProduct {
    private String name;

    private String code;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private String description;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private String image;

    @Override
    public IOrderPositionProduct create(Product product) {
        return OrderPositionProductForClient.builder()
                .code(product.getCode())
                .name(product.getName())
                .description(Optional.ofNullable(product.getDescription()).orElse(""))
                .image(Optional.ofNullable(product.getImage()).orElse(""))
                .build();
    }

}
