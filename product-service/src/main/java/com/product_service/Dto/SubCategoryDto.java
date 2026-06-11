package com.product_service.Dto;

public class SubCategoryDto {

    private Integer id;
    private String name;
    private CategoryDto category;

    // --- Constructors ---
    public SubCategoryDto() {
    }

    public SubCategoryDto(Integer id, String name, CategoryDto category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    // --- Getters and Setters ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryDto getCategory() {
        return category;
    }

    public void setCategory(CategoryDto category) {
        this.category = category;
    }
}