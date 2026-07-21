package com.wis.product_service.service;

import com.wis.product_service.dto.request.CreateProductRequest;
import com.wis.product_service.dto.response.CategoryRankingResponse;
import com.wis.product_service.dto.response.DashboardResponse;
import com.wis.product_service.dto.response.ProductAnalyticsResponse;
import com.wis.product_service.dto.response.ProductResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    ProductResponse create(CreateProductRequest request);

    Page<ProductResponse> getAll(int page, int size, String sortBy);

    ProductResponse getById(Long id);

    ProductResponse update(Long id, CreateProductRequest request);

    void delete(Long id);

    Page<ProductResponse> search(String keyword, int page, int size);

    List<DashboardResponse> getDashboard();

    List<CategoryRankingResponse> getCategoryRanking();

    ProductAnalyticsResponse analytics();

}
