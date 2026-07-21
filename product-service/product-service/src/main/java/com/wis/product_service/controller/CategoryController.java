package com.wis.product_service.controller;

import com.wis.product_service.dto.request.CreateCategoryRequest;
import com.wis.product_service.dto.response.ApiResponse;
import com.wis.product_service.dto.response.CategoryResponse;
import com.wis.product_service.dto.response.ProductResponse;
import com.wis.product_service.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CategoryResponse> create(@Valid @RequestBody CreateCategoryRequest request) {
        return ApiResponse.<CategoryResponse>builder()
                .success(true)
                .message("Category created successfully")
                .data(categoryService.create(request))
                .build();

    }

    @GetMapping
    public ApiResponse<List<CategoryResponse>> getAll() {

        return ApiResponse.<List<CategoryResponse>>builder()
                .success(true)
                .message("Success")
                .data(categoryService.getAll())
                .build();

    }
}
