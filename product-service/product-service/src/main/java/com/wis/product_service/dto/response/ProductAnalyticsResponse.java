package com.wis.product_service.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
public class ProductAnalyticsResponse {

    private Long totalProduct;

    private Integer totalStock;

    private BigDecimal inventoryValue;

    private Double averagePrice;

    private BigDecimal highestPrice;

    private BigDecimal lowestPrice;

    private Long outOfStock;

    private List<ProductResponse> topProducts;

    private Map<String, Long> productByCategory;

}
