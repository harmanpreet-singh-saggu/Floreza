package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productID;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "brandID", referencedColumnName = "brandID")
    private Brand brandID;
    
    private String Details;
    private int Price;
    private int OfferPrice;
    private String discount;
    private String photo;
    
    @Transient
    private int[] categoryID;

    
    public Products(Brand brandID, String Details, int Price, int OfferPrice, String discount, String photo,int[] categoryID) {
        this.brandID = brandID;
        this.Details = Details;
        this.Price = Price;
        this.OfferPrice = OfferPrice;
        this.discount = discount;
        this.photo = photo;
        this.categoryID = categoryID;
    }
    
    public Products() {
        
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public Brand getBrandID() {
        return brandID;
    }

    public void setBrandID(Brand brandID) {
        this.brandID = brandID;
    }

    public String getDetails() {
        return Details;
    }

    public void setDetails(String Details) {
        this.Details = Details;
    }

    public int getPrice() {
        return Price;
    }

    public void setPrice(int Price) {
        this.Price = Price;
    }

    public int getOfferPrice() {
        return OfferPrice;
    }

    public void setOfferPrice(int OfferPrice) {
        this.OfferPrice = OfferPrice;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public int[] getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int[] categoryID) {
        this.categoryID = categoryID;
    }
    
    
    @Override
    public String toString() 
    {
        return "{\"productID\":"+productID+", \"brandID\":\""+brandID+"\",\"details\":\""+Details+"\",\"price\":\""+Price+"\",\"offerPrice\":\""+OfferPrice+"\",\"discount\":\""+discount+"\",\"photo\":"+photo+"}";    
    }
}
