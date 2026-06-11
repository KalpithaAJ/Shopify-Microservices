package com.product_service.Dto;

public class ImagesDto {

    private Integer id;
    private String url;

    // --- Constructors ---
    public ImagesDto() {
    }

    public ImagesDto(Integer id, String url) {
        this.id = id;
        this.url = url;
    }

    // --- Getters and Setters ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}