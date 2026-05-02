package com.example.Shopify.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class ProductSpecificationCategory {
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int specificationCategoryID;
    
    @NotBlank(message = "Category name is mandatory !")
    private String categoryName;

    public ProductSpecificationCategory(String categoryName) {
        this.categoryName = categoryName;
    }
    
    public ProductSpecificationCategory() {

    }

    public int getSpecificationCategoryID() {
        return specificationCategoryID;
    }

    public void setSpecificationCategoryID(int specificationCategoryID) {
        this.specificationCategoryID = specificationCategoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
    
}
