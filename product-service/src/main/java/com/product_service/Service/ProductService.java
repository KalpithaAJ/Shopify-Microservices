package com.product_service.Service;

import com.product_service.Dto.ProductDto;

import java.util.List;

public interface ProductService {

  List<ProductDto> searchProducts(String keyword);
}
