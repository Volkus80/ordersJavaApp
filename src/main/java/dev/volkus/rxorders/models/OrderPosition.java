package dev.volkus.rxorders.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

/**
 * @author Vladimir Kazakov
 */

@Entity
@Table(name = "order_position")
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrderPosition {

    @Builder
    public OrderPosition(Order order, Product product, BigDecimal quantity, BigDecimal sum, BigDecimal collectedQuantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.sum = sum;
        this.collectedQuantity = collectedQuantity;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id", referencedColumnName = "order_id", nullable = false)
    private Order order;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", referencedColumnName = "id", nullable = false)
    private Product product;

    @Positive
    @NotNull
    @Column(name = "quantity", nullable = false)
    private BigDecimal quantity;

    @Positive
    @NotNull
    @Column(name = "sum", nullable = false)
    private BigDecimal sum;


    @Column(name = "collected_quantity", nullable = false )
    private BigDecimal collectedQuantity;

}
