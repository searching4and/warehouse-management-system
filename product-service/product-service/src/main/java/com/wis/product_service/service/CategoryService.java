package com.wis.product_service.service;

import com.wis.product_service.dto.request.CreateCategoryRequest;
import com.wis.product_service.dto.response.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse create(CreateCategoryRequest request);

    List<CategoryResponse> getAll();

}
