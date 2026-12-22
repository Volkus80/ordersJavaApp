package dev.volkus.rxorders.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import org.springframework.transaction.annotation.Transactional;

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
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
@EqualsAndHashCode
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(name = "order_id")
    private int id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "status_id", referencedColumnName = "id", nullable = false)
    private OrderStatus statusRef;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "priority_id", nullable = false, referencedColumnName = "id")
    private OrderPriority priorityRef;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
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

    @Transactional
    public String getStatus() {return statusRef.getName();}

    @Transactional
    public String getPriority() {return priorityRef.getName();}

    @Builder
    public Order(OrderStatus statusRef, OrderPriority priorityRef, User clientRef, Instant creationDate, Instant deadline, User collectorRef, BigDecimal sum, boolean isPayed) {
        this.statusRef = statusRef;
        this.priorityRef = priorityRef;
        this.clientRef = clientRef;
        this.creationDate = creationDate;
        this.deadline = deadline;
        this.collectorRef = collectorRef;
        this.sum = sum;
        this.isPayed = isPayed;
    }
}
