package com.product_service.mapper;

import com.product_service.Dto.ProductDto;
import com.product_service.entity.Product;
import org.modelmapper.ModelMapper;

public class ProductMapper {

    private static final ModelMapper mapper = new ModelMapper();

    public static ProductDto ConvertProductToDto(Product product) {
        if (product == null) {
            return null;
        }
        return mapper.map(product, ProductDto.class);
    }
}