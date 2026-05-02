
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
public class ProductVarient {
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productVarientID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "colorID", referencedColumnName = "colorID")
    private Color colorID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sizeID", referencedColumnName = "sizeID")
    private Size sizeID;
    
    @NotBlank(message="Price can't be blank !")
    private String price;
    
    private String photo;

    public ProductVarient(Products productID, Color colorID, Size sizeID,String price,String photo) {
        this.productID = productID;
        this.colorID = colorID;
        this.sizeID = sizeID;
        this.price = price;
        this.photo = photo;
    }
    
    
    public ProductVarient() {

    }

    public int getProductVarientID() {
        return productVarientID;
    }

    public void setProductVarientID(int productVarientID) {
        this.productVarientID = productVarientID;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    public Color getColorID() {
        return colorID;
    }

    public void setColorID(Color colorID) {
        this.colorID = colorID;
    }

    public Size getSizeID() {
        return sizeID;
    }

    public void setSizeID(Size sizeID) {
        this.sizeID = sizeID;
    }
    
    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
    
    
}
