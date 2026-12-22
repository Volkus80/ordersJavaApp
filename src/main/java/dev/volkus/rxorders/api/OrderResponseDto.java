package dev.volkus.rxorders.api;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * @author Vladimir Kazakov
 */
public record OrderResponseDto(
        int id,
        String status,
        String priority,
        UserResponseDto client,
        Instant deadline,
        Instant creationDate,
        List<IOrderPositionResponseDto> positions,
        BigDecimal sum) {
}
