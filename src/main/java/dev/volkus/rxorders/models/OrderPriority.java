package dev.volkus.rxorders.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

/**
 * @author Vladimir Kazakov
 */
@Entity
@Table(name = "Order_Priority")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class OrderPriority {
    @Id
    private int id;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
}
