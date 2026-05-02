package com.example.Shopify.demo.RequestModel;

import com.example.Shopify.demo.models.Brand;
import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public class AddProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "brandID", referencedColumnName = "brandID")
    private Brand brandID;
    
    @NotBlank(message = "Product Detail can't be blank!")
    private String Details;
    
    @NotNull(message= "Price can't be blank!")
    private int Price;
    
    @NotNull(message = "Offer Price can't be blank!")
    private int OfferPrice;
    
    @NotBlank(message = "Discount can't be blank!")
    private String discount;

    private String photo;

    private int[] categoryID;

    public AddProduct(Brand brandID, String Details, int Price, int OfferPrice, String discount, String photo, int[] categoryID) {
        this.brandID = brandID;
        this.Details = Details;
        this.Price = Price;
        this.OfferPrice = OfferPrice;
        this.discount = discount;
        this.photo = photo;
        this.categoryID = categoryID;
    }

    public AddProduct() {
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
    
    
}
