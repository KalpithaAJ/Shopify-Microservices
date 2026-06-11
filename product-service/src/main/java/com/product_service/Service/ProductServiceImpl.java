package com.product_service.Service;

import com.product_service.Dto.ProductDto;
import com.product_service.entity.Product;
import com.product_service.mapper.ProductMapper; // Assuming you have a ProductMapper class
import com.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductDto> searchProducts(String keyword) {
        // 1. Guard clause: if the keyword is empty, return an empty list immediately
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // 2. Fetch data from database using your custom JPQL query method
        List<Product> products = productRepository.searchProducts(keyword.trim());
        List<ProductDto> dtoList = new ArrayList<>();

        // 3. Loop through the entities and map them to DTOs
        if (products != null) {
            for (Product p : products) {
                ProductDto dto = ProductMapper.ConvertProductToDto(p);
                dtoList.add(dto);
            }
        }


        return dtoList;
    }
}