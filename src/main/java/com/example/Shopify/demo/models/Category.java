package com.example.Shopify.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class Category {
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int categoryID;

    
    @NotBlank(message = "Category name can't be blank!")
    private String categoryName;
 
    private String photo;
      
    @NotNull(message = "The above field must not be blank.")
    private int parentid;

    public Category(String categoryName, String photo, int parentid) {
        this.categoryName = categoryName;
        this.photo = photo;
        this.parentid = parentid;
    }

    public Category() {

    }
    
    public int getCategoryID() {
        return categoryID;
    }

    public void setCategoryID(int categoryID) {
        this.categoryID = categoryID;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public int getParentid() {
        return parentid;
    }

    public void setParentid(int parentid) {
        this.parentid = parentid;
    }
    
    @Override
    public String toString() 
    {
        return "{\"categoryID\":"+categoryID+", \"categoryname\":\""+categoryName+"\",\"photo\":\""+photo+"\",\"parentID\":"+parentid+"}";    
    }
    
}
