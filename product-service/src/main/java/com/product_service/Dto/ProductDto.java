package com.product_service.Dto;

import java.util.List;

public class ProductDto {

    private Integer id;
    private String name;
    private SubCategoryDto subCategory; // Transfers sub-category metadata
    private List<BrandDto> brands;      // Transfers associated nested brands

    // --- Constructors ---
    public ProductDto() {
    }

    public ProductDto(Integer id, String name, SubCategoryDto subCategory, List<BrandDto> brands) {
        this.id = id;
        this.name = name;
        this.subCategory = subCategory;
        this.brands = brands;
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

    public SubCategoryDto getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(SubCategoryDto subCategory) {
        this.subCategory = subCategory;
    }

    public List<BrandDto> getBrands() {
        return brands;
    }

    public void setBrands(List<BrandDto> brands) {
        this.brands = brands;
    }
}