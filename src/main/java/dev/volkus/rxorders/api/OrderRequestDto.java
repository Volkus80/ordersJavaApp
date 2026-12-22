package dev.volkus.rxorders.api;

/**
 * @author Vladimir Kazakov
 */

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequestDto {
    @NotNull
    @NotBlank
    String login;

    @NotNull(message = "Поле позиции пустое")
    List<OrderPositionRequestDto> positions;

    @NotNull(message = "Пустое значение суммы")
    @Positive(message = "Значение суммы должно быть больше 0")
    double sum;
}
