package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ProductPhotos {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productPhotosID;
    
    private String photo;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;

    public ProductPhotos(String photo, Products productID) {
        this.photo = photo;
        this.productID = productID;
    }
    
    public ProductPhotos() {

    }

    public int getProductPhotosID() {
        return productPhotosID;
    }

    public void setProductPhotosID(int productPhotosID) {
        this.productPhotosID = productPhotosID;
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
    
    @Override
    public String toString() 
    {
        return "{\"productphotoID\":"+productPhotosID+", \"productID\":\""+productID+"\",\"photo\":"+photo+"}";    
    }
    
}
