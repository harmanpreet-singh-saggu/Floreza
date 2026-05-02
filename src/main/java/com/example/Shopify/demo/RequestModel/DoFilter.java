package com.example.Shopify.demo.RequestModel;

import com.example.Shopify.demo.models.Brand;
import com.example.Shopify.demo.models.Color;
import com.example.Shopify.demo.models.Size;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class DoFilter {
    
    private int colorID;
    private int sizeID;
    private int brandID;
    private int categoryID;

    public DoFilter(int colorID, int sizeID, int brandID,int categoryID) {
        this.colorID = colorID;
        this.sizeID = sizeID;
        this.brandID = brandID;
        this.categoryID = categoryID;
    }

    public DoFilter() {
    }

    public int getColorID() {
        return colorID;
    }

    public void setColorID(int colorID) {
        this.colorID = colorID;
    }

    public int getSizeID() {
        return sizeID;
    }

    public void setSizeID(int sizeID) {
        this.sizeID = sizeID;
    }

    public int getBrandID() {
        return brandID;
    }

    public void setBrandID(int brandID) {
        this.brandID = brandID;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }
    
    
}
