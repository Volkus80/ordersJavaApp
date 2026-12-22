package dev.volkus.rxorders.services;

import dev.volkus.rxorders.dto.OrderPositionRepository;
import dev.volkus.rxorders.dto.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author Vladimir Kazakov
 */
@Service
@Transactional
@RequiredArgsConstructor
public class OrderPositionService {
    private final OrderPositionRepository orderPositionRepository;
    private final ProductRepository productRepository;
}
