package com.product_service.Service;

import com.product_service.Dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    public List<CategoryDto> findAll();

    public CategoryDto findByCategoryId(long id);

    public CategoryDto findByCategoryName(String name);


}
