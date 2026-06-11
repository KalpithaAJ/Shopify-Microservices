package com.product_service.repository;

import com.product_service.entity.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubCategoryRepository extends JpaRepository<SubCategory, Integer> {
    // Finds all subcategories belonging to a specific parent category ID
    List<SubCategory> findByCategoryId(Integer categoryId);
}