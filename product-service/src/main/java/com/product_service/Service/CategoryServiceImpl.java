package com.product_service.Service;

import com.product_service.Dto.CategoryDto;
import com.product_service.entity.Category;
import com.product_service.mapper.CategoryMapper;
import com.product_service.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryDto> findAll() {
       List <Category>  categories= categoryRepository.findAll();
       List<CategoryDto> dtoList = new ArrayList<>();
        for(Category c: categories){
            CategoryDto categoryDto = CategoryMapper.ConvertCategoryToDto(c);
            dtoList.add(categoryDto);
        }

         return dtoList;
    }

    @Override
    public CategoryDto findByCategoryId(long id) {
        return null;
    }

    @Override
    public CategoryDto findByCategoryName(String name) {
        return null;
    }
}
