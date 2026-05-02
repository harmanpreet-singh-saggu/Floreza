package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class ProductSpecCateValue {
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int valueID;
    
    @NotBlank(message="Value is mandatory !")
    private String value;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "specificationCategoryID", referencedColumnName = "specificationCategoryID")
    private ProductSpecificationCategory specificationCategoryID;

    public ProductSpecCateValue(String value, Products productID, ProductSpecificationCategory specificationCategoryID) {
        this.value = value;
        this.productID = productID;
        this.specificationCategoryID = specificationCategoryID;
    }

    public ProductSpecCateValue() {
    }

    public int getValueID() {
        return valueID;
    }

    public void setValueID(int valueID) {
        this.valueID = valueID;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    public ProductSpecificationCategory getSpecificationCategoryID() {
        return specificationCategoryID;
    }

    public void setSpecificationCategoryID(ProductSpecificationCategory specificationCategoryID) {
        this.specificationCategoryID = specificationCategoryID;
    }
    
    
}
