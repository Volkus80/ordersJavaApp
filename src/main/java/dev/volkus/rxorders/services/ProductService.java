package dev.volkus.rxorders.services;
import dev.volkus.rxorders.api.*;
import dev.volkus.rxorders.dto.ProductRepository;
import dev.volkus.rxorders.models.Product;
import dev.volkus.rxorders.utils.ValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Vladimir Kazakov
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ValidationService validationService;


    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Product findByCode(String code) {
        return productRepository.findProductByCode(code)
                .orElseThrow(() -> new ProductNotExistsException(String.format("Товар с артикулом/кодом %s не существует", code)));
    }

    @Transactional
    public Product createProduct(Product product, BindingResult bindingResult) {
        validationService.throwIfError(bindingResult, (errorMessage) -> new ProductNotCreatedException(errorMessage));

        if(productRepository.existsByCode(product.getCode())) {
            throw new ProductExistsException("Товар с таким кодом/артикулом уже существует");
        }
        return  productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Product product, BindingResult bindingResult) {
        validationService.throwIfError(bindingResult, (message) -> new ProductNotChangedException(message));
        if(!productRepository.existsByCode(product.getCode())) {
            throw new ProductNotExistsException("Товара с таким кодом/артикулом не существует");
        }
        return productRepository.save(product);
    }

//    @Transactional
//    public Product decreaseProductQuantity(String productCode, double quantity) {
//        Product product = findByCode(productCode);
//        int result = productRepository.decreaseProductQuantity(productCode, new BigDecimal(String.valueOf(quantity)));
//        if(result == 0) {
//            throw new ProductNotEnoughException("Не достаточное количество товара " + product.getName());
//        }
//
//
//
//        return product;
//    }
}
