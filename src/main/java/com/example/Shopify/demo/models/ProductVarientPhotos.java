package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ProductVarientPhotos {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productVarientPhotosID;
    
    private String photo;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productVarientID", referencedColumnName = "productVarientID")
    private ProductVarient productVarientID;

    public ProductVarientPhotos(String photo, Products productID, ProductVarient productVarientID) {
        this.photo = photo;
        this.productID = productID;
        this.productVarientID = productVarientID;
    }

    public ProductVarientPhotos() {
    }

    public int getProductVarientPhotosID() {
        return productVarientPhotosID;
    }

    public void setProductVarientPhotosID(int productVarientPhotosID) {
        this.productVarientPhotosID = productVarientPhotosID;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    public ProductVarient getProductVarientID() {
        return productVarientID;
    }

    public void setProductVarientID(ProductVarient productVarientID) {
        this.productVarientID = productVarientID;
    }
    
    @Override
    public String toString() 
    {
        return "{\"productvarientphotoID\":"+productVarientPhotosID+", \"productID\":\""+productID+"\",\"productvarientID\":\""+productVarientID+"\",\"photo\":"+photo+"}";    
    }
    
}
