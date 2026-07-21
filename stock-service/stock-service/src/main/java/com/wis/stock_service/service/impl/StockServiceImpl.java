package com.wis.stock_service.service.impl;

import com.wis.stock_service.client.ProductClient;
import com.wis.stock_service.dto.request.StockInRequest;
import com.wis.stock_service.dto.request.StockOutRequest;
import com.wis.stock_service.dto.response.ProductResponse;
import com.wis.stock_service.dto.response.StockResponse;
import com.wis.stock_service.entity.MovementType;
import com.wis.stock_service.entity.Stock;
import com.wis.stock_service.entity.StockMovement;
import com.wis.stock_service.repository.StockMovementRepository;
import com.wis.stock_service.repository.StockRepository;
import com.wis.stock_service.service.StockService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;
    private final StockMovementRepository movementRepository;
    private final ProductClient productClient;

    @Override
    public StockResponse stockIn(StockInRequest request) {

        ProductResponse product =
                productClient.getProduct(request.getProductId());

        Stock stock = stockRepository
                .findByProductId(request.getProductId())
                .orElse(
                        Stock.builder()
                                .productId(request.getProductId())
                                .quantity(0)
                                .build()
                );

        stock.setQuantity(stock.getQuantity() + request.getQuantity());

        stockRepository.save(stock);

        movementRepository.save(
                StockMovement.builder()
                        .productId(request.getProductId())
                        .quantity(request.getQuantity())
                        .movementType(MovementType.IN)
                        .build()
        );

        return StockResponse.builder()
                .productId(product.getId())
                .productName(product.getName())
                .quantity(stock.getQuantity())
                .build();

    }

    @Override
    public StockResponse stockOut(StockOutRequest request) {

        ProductResponse product =
                productClient.getProduct(request.getProductId());

        Stock stock = stockRepository.findByProductId(request.getProductId())
                .orElseThrow(() ->
                        new RuntimeException("Stock not found"));

        if (stock.getQuantity() < request.getQuantity()) {
            throw new RuntimeException("Stock is not enough");
        }

        stock.setQuantity(stock.getQuantity() - request.getQuantity());

        stockRepository.save(stock);

        movementRepository.save(
                StockMovement.builder()
                        .productId(request.getProductId())
                        .quantity(request.getQuantity())
                        .movementType(MovementType.OUT)
                        .build()
        );

        return StockResponse.builder()
                .productId(product.getId())
                .productName(product.getName())
                .quantity(stock.getQuantity())
                .build();
    }

    @Override
    public StockResponse getStock(Long productId) {

        ProductResponse product = productClient.getProduct(productId);

        Stock stock = stockRepository.findByProductId(productId)
                .orElseThrow(() ->
                        new RuntimeException("Stock not found"));

        return StockResponse.builder()
                .productId(product.getId())
                .productName(product.getName())
                .quantity(stock.getQuantity())
                .build();
    }
}
