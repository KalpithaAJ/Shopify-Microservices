package com.product_service.Dto;

import java.math.BigDecimal;
import java.util.List;

public class BrandDto {

    private Integer id;
    private String name;
    private BigDecimal price;
    private List<SizeDto> sizes;
    private List<ImagesDto> images;

    // --- Constructors ---
    public BrandDto() {
    }

    public BrandDto(Integer id, String name, BigDecimal price, List<SizeDto> sizes, List<ImagesDto> images) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.sizes = sizes;
        this.images = images;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public List<SizeDto> getSizes() {
        return sizes;
    }

    public void setSizes(List<SizeDto> sizes) {
        this.sizes = sizes;
    }

    public List<ImagesDto> getImages() {
        return images;
    }

    public void setImages(List<ImagesDto> images) {
        this.images = images;
    }
}