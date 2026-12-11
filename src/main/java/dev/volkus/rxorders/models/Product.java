package dev.volkus.rxorders.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

/**
 * @author Vladimir Kazakov
 */
@Entity
@Table(name = "product")
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Поле name не должно быть пустым")
    @Size(max = 255)
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Поле code не должно быть пустым")
    @Size(max = 50)
    @Column(name = "code", nullable = false, length = 50)
    private String code;

    @NotBlank(message = "Поле loc не должно быть пустым")
    @Size(max = 20)
    @Column(name = "loc", nullable = false, length = 20)
    private String loc;

    @NotNull(message = "Нет значения поля price")
    @Positive(message = "Поле price должно быть больше 0")
    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @NotNull(message = "Нет значения поля quantity")
    @Positive(message = "Поле quantity должно быть больше 0")
    @Column(name = "quantity", nullable = false)
    private BigDecimal quantity;

    @Size(max = 255)
    @Column(name = "description")
    private String description;

    @Column(name = "image", columnDefinition = "varchar")
    private String image;

}
