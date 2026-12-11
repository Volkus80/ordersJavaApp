package dev.volkus.rxorders.dto;

import dev.volkus.rxorders.models.Product;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends CrudRepository<Product, Integer> {

    @Override
    List<Product> findAll();

    boolean existsByCode(String code);

    Optional<Product> findProductByCode(String code);
}
