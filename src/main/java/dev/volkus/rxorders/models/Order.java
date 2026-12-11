package dev.volkus.rxorders.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * @author Vladimir Kazakov
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "order_id")
    private int id;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "status_id", referencedColumnName = "id", nullable = false)
    private OrderStatus statusRef;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "priority_id", nullable = false, referencedColumnName = "id")
    private OrderPriority priorityRef;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "client_id", referencedColumnName = "id")
    private User clientRef;

    @NotNull
    @Column(name = "creation_date", nullable = false)
    private Instant creationDate;

    @NotNull
    @Column(name = "deadline", nullable = false)
    private Instant deadline;

    @ManyToOne
    @JoinColumn(name = "collector_id", referencedColumnName = "id")
    private User collectorRef;

    @NotNull
    @Positive
    @Column(name = "sum", nullable = false)
    private BigDecimal sum;

    @NotNull
    @Column(name = "is_payed", nullable = false)
    private boolean isPayed = false;

    @OneToMany(mappedBy = "order")
    private List<OrderPosition> orderPositions;

    @Transient
    public String getStatus() {return statusRef.getName();}

    @Transient
    public String getPriority() {return priorityRef.getName();}
}
