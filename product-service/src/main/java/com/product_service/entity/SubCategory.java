package com.product_service.entity;

import jakarta.persistence.*;
// FIX 1: Changed Hibernate's Set import to Java's Utility Set
import java.util.Set;
import java.util.LinkedHashSet;

@Entity
@Table(name = "sub_category")
public class SubCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // FIX 2: Changed 'product' to capitalized 'Product'
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "subCategory", orphanRemoval = true)
    private Set<Product> products = new LinkedHashSet<>();

    // FIX 3: Changed return type to capitalized 'Product'
    public Set<Product> getProducts() {
        return products;
    }

    // FIX 4: Added a setter for products (Highly recommended for JPA managed sets)
    public void setProducts(Set<Product> products) {
        this.products = products;
    }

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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}