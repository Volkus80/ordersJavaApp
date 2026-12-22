package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductRepository extends CrudRepository<Product, Integer> {

    @Override
    List<Product> findAll();

    boolean existsByCode(String code);

    Optional<Product> findProductByCode(String code);

    @Modifying(clearAutomatically = true)
    @Query(value = "update product set quantity = quantity - :quantity where code = :code and quantity >= :quantity", nativeQuery = true)
    int decreaseProductQuantity(@Param("code") String code, @Param("quantity") BigDecimal quantity);


    @Modifying(clearAutomatically = true)
    @Query(value = "update product set quantity = quantity + :quantity where code = :code", nativeQuery = true)
    int increaseProductQuantity(@Param("code") String code, @Param("quantity") BigDecimal quantity);
}
