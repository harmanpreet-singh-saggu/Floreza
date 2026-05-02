package com.example.Shopify.demo.RequestModel;

import com.example.Shopify.demo.models.Size;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;


public class selectionSizeQuantity {
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "sizeID", referencedColumnName = "sizeID")
    private Size sizeID;
    
    private int quantity;

    public selectionSizeQuantity(Size sizeID,int quantity) {
        this.sizeID = sizeID;
        this.quantity = quantity;
    }

    public selectionSizeQuantity() {
        quantity = 1;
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
    
    
}
