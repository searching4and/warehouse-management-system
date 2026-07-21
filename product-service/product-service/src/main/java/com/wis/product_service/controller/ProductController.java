package com.wis.product_service.controller;

import com.wis.product_service.dto.request.CreateProductRequest;
import com.wis.product_service.dto.response.*;
import com.wis.product_service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> create(
            @Valid @RequestBody CreateProductRequest request) {

        return ApiResponse.<ProductResponse>builder()
                .success(true)
                .message("Product created successfully")
                .data(productService.create(request))
                .build();

    }

    @GetMapping
    public ApiResponse<Page<ProductResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort

    ) {
        return ApiResponse.<Page<ProductResponse>>builder()
                .success(true)
                .message("Success")
                .data(productService.getAll(page,size,sort))
                .build();

    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> getById(@PathVariable Long id) {

        return ApiResponse.<ProductResponse>builder()
                .success(true)
                .message("Success")
                .data(productService.getById(id))
                .build();
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id,
                                  @Valid @RequestBody CreateProductRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }

    @GetMapping("/search")
    public ApiResponse<Page<ProductResponse>> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.<Page<ProductResponse>>builder()
                .success(true)
                .message("Search Success")
                .data(productService.search(keyword, page, size))
                .build();
    }

    @GetMapping("/dashboard")
    public ApiResponse<List<DashboardResponse>> dashboard() {

        return ApiResponse.<List<DashboardResponse>>builder()
                .success(true)
                .message("Dashboard")
                .data(productService.getDashboard())
                .build();

    }

    @GetMapping("/ranking")
    public ApiResponse<List<CategoryRankingResponse>> ranking() {

        return ApiResponse.<List<CategoryRankingResponse>>builder()
                .success(true)
                .message("Ranking")
                .data(productService.getCategoryRanking())
                .build();

    }

    @GetMapping("/analytics")
    public ApiResponse<ProductAnalyticsResponse> analytics() {

        return ApiResponse.<ProductAnalyticsResponse>builder()
                .success(true)
                .message("Analytics")
                .data(productService.analytics())
                .build();
    }
}
