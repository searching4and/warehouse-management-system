package com.wis.product_service.service.impl;

import com.wis.product_service.dto.request.CreateProductRequest;
import com.wis.product_service.dto.response.CategoryRankingResponse;
import com.wis.product_service.dto.response.DashboardResponse;
import com.wis.product_service.dto.response.ProductAnalyticsResponse;
import com.wis.product_service.dto.response.ProductResponse;
import com.wis.product_service.entity.Category;
import com.wis.product_service.entity.Product;
import com.wis.product_service.exception.ResourceNotFoundException;
import com.wis.product_service.repository.CategoryRepository;
import com.wis.product_service.repository.ProductRepository;
import com.wis.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponse create(CreateProductRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();

        product = productRepository.save(product);

        return mapToResponse(product);
    }

    @Override
    public Page<ProductResponse> getAll(int page, int size, String sortBy) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sortBy));

        return productRepository.findAll(pageable)
                .map(this::mapToResponse);

    }

    @Override
    public ProductResponse getById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public ProductResponse update(Long id, CreateProductRequest request) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setCategory(category);

        productRepository.save(product);

        return mapToResponse(product);
    }

    @Override
    public void delete(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        productRepository.delete(product);
    }

    private ProductResponse mapToResponse(Product product) {

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .category(product.getCategory().getName())
                .build();
    }

    @Override
    public Page<ProductResponse> search(String keyword, int page, int size) {
        Pageable pageable =
                PageRequest.of(page,size);

        return productRepository
                .findByNameContainingIgnoreCase(keyword,pageable)
                .map(this::mapToResponse);

    }

    @Override
    public List<DashboardResponse> getDashboard() {
        return productRepository.getDashboard();
    }

    @Override
    public List<CategoryRankingResponse> getCategoryRanking() {
        return productRepository.getCategoryRanking();
    }

    @Override
    public ProductAnalyticsResponse analytics() {

        List<Product> products = productRepository.findAll();

        // Total Product
        long totalProduct = products.size();

        // Total Stock
        int totalStock = products.stream()
                .map(Product::getStock)
                .reduce(0, Integer::sum);

        // Total Inventory Value
        BigDecimal inventoryValue = products.stream()
                .map(product ->
                        product.getPrice()
                                .multiply(BigDecimal.valueOf(product.getStock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Average Price
        double averagePrice = products.stream()
                .collect(Collectors.averagingDouble(
                        product -> product.getPrice().doubleValue()
                ));

        // Highest Price
        BigDecimal highestPrice = products.stream()
                .map(Product::getPrice)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // Lowest Price
        BigDecimal lowestPrice = products.stream()
                .map(Product::getPrice)
                .min(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);

        // Out Of Stock
        long outOfStock = products.stream()
                .filter(product -> product.getStock() == 0)
                .count();

        // Top 5 Product
        List<ProductResponse> topProducts = products.stream()
                .sorted(Comparator.comparing(Product::getStock).reversed())
                .limit(5)
                .map(this::mapToResponse)
                .toList();

        // Product per Category
        Map<String, Long> productByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        product -> product.getCategory().getName(),
                        Collectors.counting()
                ));

        return ProductAnalyticsResponse.builder()
                .totalProduct(totalProduct)
                .totalStock(totalStock)
                .inventoryValue(inventoryValue)
                .averagePrice(averagePrice)
                .highestPrice(highestPrice)
                .lowestPrice(lowestPrice)
                .outOfStock(outOfStock)
                .topProducts(topProducts)
                .productByCategory(productByCategory)
                .build();
    }
}
