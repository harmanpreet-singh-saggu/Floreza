package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class OrderDetails {
    
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderDetailID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "productID", referencedColumnName = "productID")
    private Products productID;

    public OrderDetails(Products productID) {
        this.productID = productID;
    }

    public OrderDetails() {
    }

    public int getOrderDetailID() {
        return orderDetailID;
    }

    public void setOrderDetailID(int orderDetailID) {
        this.orderDetailID = orderDetailID;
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
        return "{\"orderDetailID\":"+orderDetailID+",\"productID\":"+productID+"}";    
    }
}
