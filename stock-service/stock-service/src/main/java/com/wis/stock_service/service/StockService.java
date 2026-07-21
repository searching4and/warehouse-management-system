package com.wis.stock_service.service;

import com.wis.stock_service.dto.request.StockInRequest;
import com.wis.stock_service.dto.request.StockOutRequest;
import com.wis.stock_service.dto.response.StockResponse;

public interface StockService {

    StockResponse stockIn(StockInRequest request);

    StockResponse stockOut(StockOutRequest request);

    StockResponse getStock(Long productId);

}
