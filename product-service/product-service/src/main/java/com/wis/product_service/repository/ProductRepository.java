package com.wis.product_service.repository;

import com.wis.product_service.dto.response.CategoryRankingResponse;
import com.wis.product_service.dto.response.DashboardResponse;
import com.wis.product_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);

    boolean existsByName(String name);

    Page<Product> findByNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );

    @Query(value = """
            SELECT
                c.name AS category,
                COUNT(p.id) AS totalProduct,
                COALESCE(SUM(p.stock), 0) AS totalStock,
                COALESCE(SUM(p.stock * p.price), 0) AS inventoryValue
            FROM products p
            JOIN categories c
            ON p.category_id = c.id
            GROUP BY c.name
            ORDER BY inventoryValue DESC
            """, nativeQuery = true)
    List<DashboardResponse> getDashboard();

    @Query(value = """
            SELECT
                c.name AS category,
                SUM(p.stock) AS totalStock,
                RANK() OVER (
                    ORDER BY SUM(p.stock) DESC
                ) AS ranking
            FROM products p
            JOIN categories c
            ON p.category_id = c.id
            GROUP BY c.name
            """, nativeQuery = true)
    List<CategoryRankingResponse> getCategoryRanking();
}
