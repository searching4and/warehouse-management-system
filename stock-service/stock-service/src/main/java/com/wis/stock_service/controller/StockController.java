package com.wis.stock_service.controller;

import com.wis.stock_service.dto.request.StockInRequest;
import com.wis.stock_service.dto.request.StockOutRequest;
import com.wis.stock_service.dto.response.ApiResponse;
import com.wis.stock_service.dto.response.StockResponse;
import com.wis.stock_service.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping("/in")
    public ApiResponse<StockResponse> stockIn(
            @Valid @RequestBody StockInRequest request) {

        return ApiResponse.<StockResponse>builder()
                .success(true)
                .message("Stock added successfully")
                .data(stockService.stockIn(request))
                .build();
    }

    @PostMapping("/out")
    public ApiResponse<StockResponse> stockOut(
            @Valid @RequestBody StockOutRequest request) {

        return ApiResponse.<StockResponse>builder()
                .success(true)
                .message("Stock reduced successfully")
                .data(stockService.stockOut(request))
                .build();
    }

    @GetMapping("/{productId}")
    public ApiResponse<StockResponse> getStock(
            @PathVariable Long productId) {

        return ApiResponse.<StockResponse>builder()
                .success(true)
                .message("Success")
                .data(stockService.getStock(productId))
                .build();
    }
}
