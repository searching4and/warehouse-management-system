package com.wis.stock_service.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StockResponse {

    private Long productId;

    private String productName;

    private Integer quantity;

}
