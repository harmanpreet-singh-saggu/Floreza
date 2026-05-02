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
public class Orders {

    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private User userID;
    
    private String totalAmount;
    private String date;
    private String orderStatus;
    private String paymentStatus;
    private String quantity;

    public Orders(User userID, String totalAmount, String date, String orderStatus, String paymentStatus, String quantity) {
        this.userID = userID;
        this.totalAmount = totalAmount;
        this.date = date;
        this.orderStatus = orderStatus;
        this.paymentStatus = paymentStatus;
        this.quantity = quantity;
    }

    public Orders() {
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }
    
    
    
    @Override
    public String toString() 
    {
        return "{\"orderID\":"+orderID+",\"userID\":\""+userID+"\",\"totalAmount\":\""+totalAmount+"\",\"date\":\""+date+"\",\"quantity\":\""+quantity+"\",\"orderStatus\":\""+orderStatus+"\",\"paymentStatus\":"+paymentStatus+"}";    
    }
}
