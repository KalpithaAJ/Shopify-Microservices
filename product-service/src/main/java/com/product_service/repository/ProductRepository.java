package com.product_service.repository;

import com.product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // 1. Simple Search: Find products whose names contain the search keyword (Case-Insensitive)
    List<Product> findByNameContainingIgnoreCase(String keyword);

    // 2. Relational Search: Find products belonging to a specific sub-category name
    List<Product> findBySubCategoryNameContainingIgnoreCase(String subCategoryName);

    // 3. Advanced Deep Search: Search across Product Name, Sub-Category Name, and Brand Name all at once
    @Query("SELECT DISTINCT p FROM Product p " +
            "LEFT JOIN p.subCategory sc " +
            "LEFT JOIN p.brands b " +
            "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(sc.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(b.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);
}