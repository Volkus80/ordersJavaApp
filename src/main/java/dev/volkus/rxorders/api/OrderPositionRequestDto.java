package dev.volkus.rxorders.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Vladimir Kazakov
 */

@Data
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderPositionRequestDto {
    @NotNull(message = "Поле productCode пустое")
    @NotBlank(message = "Поле productCode пустое")
    String productCode;

    @NotNull(message = "Поле quantity пустое")
    @Positive(message = "Поле quantity должно быть больше 0")
    double quantity;

    @NotNull(message = "Поле sum пустое")
    @Positive(message = "Поле sum должно быть больше 0")
    double sum;
}
