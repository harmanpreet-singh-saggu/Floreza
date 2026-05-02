package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;

@Entity
public class UserCart {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cartID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private User userID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productVarientID", referencedColumnName = "productVarientID")
    private ProductVarient productVarientID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sizeID", referencedColumnName = "sizeID")
    private Size sizeID;
    
    private int quantity;
    
    @Transient
    private int totalPrice;

    public UserCart(Products productID, User userID, Size sizeID,ProductVarient productVarientID, int quantity, int totalPrice) {
        this.productID = productID;
        this.userID = userID;
        this.sizeID = sizeID;
        this.productVarientID = productVarientID;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public UserCart() {
    }

    public int getCartID() {
        return cartID;
    }

    public void setCartID(int cartID) {
        this.cartID = cartID;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    public Size getSizeID() {
        return sizeID;
    }

    public void setSizeID(Size sizeID) {
        this.sizeID = sizeID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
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
        return "{\"cartID\":"+cartID+",\"userID\":\""+userID+"\",\"sizeID\":\""+sizeID+"\",\"quantity\":\""+quantity+"\",\"totalPrice\":\""+totalPrice+"\",\"productID\":"+productID+"}";    
    }
}
