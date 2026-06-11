package com.product_service.repository;

import com.product_service.entity.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SizeRepository extends JpaRepository<Size, Integer> {
    // Finds all sizes available for a specific brand ID
    List<Size> findByBrandId(Integer brandId);
}