package com.product_service.Dto;

public class SizeDto {

    private Integer id;
    private String name;
    private String quantity; // Kept as String to match your Size entity

    // --- Constructors ---
    public SizeDto() {
    }

    public SizeDto(Integer id, String name, String quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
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

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
}