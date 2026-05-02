package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class ProductCategoryMapping {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productCategoryMappingID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "categoryID", referencedColumnName = "categoryID")
    private Category categoryID;

    public ProductCategoryMapping(Products productID, Category categoryID) {
        this.productID = productID;
        this.categoryID = categoryID;
    }
    
     public ProductCategoryMapping() {

    }

    public int getProductCategoryMappingID() {
        return productCategoryMappingID;
    }

    public void setProductCategoryMappingID(int productCategoryMappingID) {
        this.productCategoryMappingID = productCategoryMappingID;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    public Category getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(Category categoryID) {
        this.categoryID = categoryID;
    }
     
     
}
