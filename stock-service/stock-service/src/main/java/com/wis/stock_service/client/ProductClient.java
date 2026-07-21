package com.wis.stock_service.client;

import com.wis.stock_service.dto.response.ApiResponse;
import com.wis.stock_service.dto.response.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final RestClient restClient;

    @Value("${product.service.url}")
    private String productServiceUrl;

    public ProductResponse getProduct(Long id) {

        ApiResponse<ProductResponse> response =
                restClient.get()
                        .uri(productServiceUrl + "/api/products/{id}", id)
                        .retrieve()
                        .body(new ParameterizedTypeReference<ApiResponse<ProductResponse>>() {});

        if (response == null || response.getData() == null) {
            throw new RuntimeException("Product not found");
        }

        return response.getData();
    }
}
